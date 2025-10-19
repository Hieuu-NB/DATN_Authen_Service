package com.example.authorizationservice.service;

import com.example.authorizationservice.dto.*;
import com.example.authorizationservice.entitys.CourseName;
import com.example.authorizationservice.entitys.Users;
import com.example.authorizationservice.repository.CourseNameRepository;
import com.example.authorizationservice.repository.UserRepository;
import com.example.authorizationservice.service.feign.FeignService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static com.example.authorizationservice.util.Constant.*;
import static com.example.authorizationservice.util.Utils.Response;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final CourseNameRepository courseNameRepository;
    //    private final ModelMapper mapper;
    private final PasswordEncoder passwordEncoder;
    private final FeignService feignService;


    @Override
    public ApiResponse<Object> register(UsersDto usersDto) {
        try {
            // check user tồn tại trong đb
            Users check = userRepository.findUserByUsernameAndEmail(usersDto.getUsername(), usersDto.getEmail());
            if (check != null && check.getId() != null) {
                return ApiResponse.builder().status(400).message("Tài khoản hoặc email đã tồn tại !").data(REGISTER_FALSE).build();
            }

            Users users = new Users();
            users.setUsername(usersDto.getUsername());
            users.setEmail(usersDto.getEmail());
            users.setPhone(usersDto.getPhone());
            users.setPasswordHash(this.passwordEncoder.encode(usersDto.getPassword()));
            users.setRole(usersDto.getRole());
            userRepository.save(users);
        } catch (Exception e) {
            return ApiResponse.builder().status(400).message(e.getMessage()).data(REGISTER_FALSE).build();
        }
        return ApiResponse.builder().status(200).message(SUCCESS).data(REGISTER_SUCCESS).build();

    }

    @Override
    public ApiResponse<Users> addCourseForUser(UserCourseNameDTO userCourseNameDTO) throws Exception {
        ApiResponse apiResponse = new ApiResponse();

        // lấy user ra và set thêm khóa học sau khi user mua vào
        Users users = userRepository.findUserByUsername(userCourseNameDTO.getUsername());

        try {
            // check xem có khóa học tồn tại theo tên hay không, gọi feign qua courseService check
            // truyền nameCourse trong userCourseNameDTO đi
            ApiResponse<CourseDTO> dtoApiResponse = feignService.findCourseByCourseName(userCourseNameDTO.getCourse_name().trim());
            if (dtoApiResponse.getStatus() != 200) {
                apiResponse.setStatus(400);
                apiResponse.setMessage("Không tìm thấy khóa học !");
                apiResponse.setData(null);
                return apiResponse;
            }
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }

        try {
            if (users != null) {
                int x = 0;
                for (int i = 0; i < users.getCourseNames().size(); i++) {
                    if (users != null && users.getCourseNames() != null && Objects.equals(userCourseNameDTO.getCourse_name().trim(), users.getCourseNames().get(i).getCourseName().trim())) {
                        x++;
                    }
                }
                // nếu x tăng nghĩa là có khóa học tồn tại rồi
                // nếu không tăng thì nghĩa là chưa có khóa nào =>> thêm khóa học
                if (x != 0) {
                    apiResponse.setStatus(400);
                    apiResponse.setMessage("Khóa học đã được đăng kí cho bạn rồi !");
                    apiResponse.setData(users);
                    return apiResponse;
                }
                // thêm khóa học vào cho user : lấy user ra và set thêm khóa học vào

                CourseName courseName = new CourseName();
                courseName.setCourseName(userCourseNameDTO.getCourse_name()); // set teen khoa hoc
                courseName.setUsers(users);
                courseName.setCompleted(1L);// đây là thứ tự bài học đ user có thể học theo tuần tự
                // trường này sẽ tăng lên khi api update tiền độ khóa học, xem phải theo trình tự, khoog dc nhảy cóc video


                List<CourseName> list = users.getCourseNames();
                list.add(courseName);
                users.setCourseNames(list);

                userRepository.save(users);

                apiResponse.setStatus(200);
                apiResponse.setMessage("Success !");
                apiResponse.setData(users);
                return apiResponse;
            } else {
                apiResponse.setStatus(400);
                apiResponse.setMessage("Không tìm thấy tên người dùng !");
                apiResponse.setData(users);
                return apiResponse;
            }
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }

    }

    @Override
    public ApiResponse<Users> showMyCourse(UsersDto usersDto) {
        ApiResponse apiResponse = new ApiResponse();
        // tìm user theo tên,
        // sau khi tìm dc user đó rồi thì sẽ lấy được các khóa học thuoojc user đó
        Users users = userRepository.findUserByUsername(usersDto.getUsername());
        if (users == null) {
            apiResponse.setStatus(400);
            apiResponse.setMessage("User không tồn tại !");
            apiResponse.setData(null);
            return apiResponse;
        }
        List<CourseDTO> list = new ArrayList<>();
        for (int i = 0; i < users.getCourseNames().size(); i++) {
            ApiResponse<CourseDTO> dtoApiResponse = feignService.findCourseByCourseName(users.getCourseNames().get(i).getCourseName().trim());
            if (dtoApiResponse.getStatus() == 200){
                list.add(dtoApiResponse.getData());
            }
        }
        apiResponse.setStatus(200);
        apiResponse.setMessage("Success !");
        apiResponse.setData(list);
        return apiResponse;
    }

    @Override
    public ApiResponse<List<Users>> showAllUser() {
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setStatus(200);
        apiResponse.setMessage("Success !");
        apiResponse.setData(userRepository.findAll());
        return apiResponse;
    }

    @Override
    public ApiResponse<List<UsersCourseDto>> showAllUserAndCourse() {
        List<Users> users = userRepository.showAllUserAndCourse();

        users.get(0).getCourseNames();

        List<UsersCourseDto> usersCourseDtoList = new ArrayList<>();


        List<String> listUserName = new ArrayList<>();
        for (int i = 0; i < users.size(); i++) {
            if (listUserName.contains(users.get(i).getUsername())){
                continue;
            }
            listUserName.add(users.get(i).getUsername());

            UsersCourseDto usersCourseDto = new UsersCourseDto();

            usersCourseDto.setId(users.get(i).getId());
            usersCourseDto.setUsername(users.get(i).getUsername());
            usersCourseDto.setEmail(users.get(i).getEmail());
            usersCourseDto.setAvatarUrl(users.get(i).getAvatarUrl());
            usersCourseDto.setRole(users.get(i).getRole());
            usersCourseDto.setPhone(users.get(i).getPhone());
            usersCourseDto.setCreatedAt(users.get(i).getCreatedAt());
            usersCourseDto.setCourseNames(users.get(i).getCourseNames());

            usersCourseDtoList.add(usersCourseDto);
        }

        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setStatus(200);
        apiResponse.setMessage("Success !");
        apiResponse.setData(usersCourseDtoList);

        return apiResponse;
    }


    @Override
    public ApiResponse<Users> editUser(Users users) {

//        Users u = userRepository.findUserByUsername()


        return null;
    }

    @Override
    public ApiResponse<Users> deleteUserByUserName(String userName) {

        Users users = userRepository.findUserByUsernames(userName);
        if (users == null) {
            ApiResponse apiResponse = new ApiResponse();
            apiResponse.setStatus(400);
            apiResponse.setMessage("Không tìm thấy User có tài khoản : " + userName);
            apiResponse.setData(null);
            return apiResponse;
        }
        courseNameRepository.deleteCourseByUserId(users.getId());
        userRepository.deleteUserByUserName(users.getId());
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setStatus(200);
        apiResponse.setMessage("Xóa tài khoản : '" + userName + "' thành công !");
        apiResponse.setData(users);
        return apiResponse;
    }

    @Override
    public ApiResponse<Object> editUserByUserName(UsersDto user) {

        Users usersInDB = userRepository.findUserByUsernames(user.getUsername());
        if (usersInDB == null){
            return Response(400,"Không tìm thấy user : " + user.getUsername(), null);
        }
        if (user.getAvatarUrl() != null){
            usersInDB.setAvatarUrl(user.getAvatarUrl());
        }
        if (user.getEmail() != null){
            usersInDB.setEmail(user.getEmail());
        }
        if (user.getPhone() != null){
            usersInDB.setPhone(user.getPhone());
        }
        if (user.getRole() != null){
            usersInDB.setRole(user.getRole());
        }

        userRepository.save(usersInDB);

        return Response(200,"Update thành công tài khoản : " +
                user.getUsername(), usersInDB.getUsername());
    }

    @Override
    public ApiResponse<Object> listTotalCourseBuyed() {
        List<CourseCountProjection> list = courseNameRepository.countCoursesByName();
        return Response(200,"Success ! " ,list);
    }

    @Override
    public ApiResponse<Object> listTeacher() {

        List<Users> list = userRepository.findAll();

        List<Users> response = list.stream().filter( x ->x != null && x.getRole() != null && x.getRole().equals("Teacher")).toList();

        return Response(200,"Success ! " ,response);
    }

    @Override
    public ApiResponse<Object> checkUserHasCourse(UserCourseNameDTO userCourseNameDTO) throws Exception {
        ApiResponse apiResponse = new ApiResponse();

        // lấy user ra và set thêm khóa học sau khi user mua vào
        Users users = userRepository.findUserByUsername(userCourseNameDTO.getUsername());

        try {
            // check xem có khóa học tồn tại theo tên hay không, gọi feign qua courseService check
            // truyền nameCourse trong userCourseNameDTO đi
            ApiResponse<CourseDTO> dtoApiResponse = feignService.findCourseByCourseName(userCourseNameDTO.getCourse_name().trim());
            if (dtoApiResponse.getStatus() != 200) {
                apiResponse.setStatus(400);
                apiResponse.setMessage("Không tìm thấy khóa học !");
                apiResponse.setData(null);
                return apiResponse;
            }
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }


        if (users != null) {
            int x = 0;
            for (int i = 0; i < users.getCourseNames().size(); i++) {
                if (users != null && users.getCourseNames() != null && Objects.equals(userCourseNameDTO.getCourse_name().trim(), users.getCourseNames().get(i).getCourseName().trim())) {
                    x++;
                }
            }
            // nếu x tăng nghĩa là có khóa học tồn tại rồi
            // nếu không tăng thì nghĩa là chưa có khóa nào =>> thêm khóa học
            if (x != 0) {
                apiResponse.setStatus(400);
                apiResponse.setMessage("Khóa học đã được đăng kí cho bạn rồi !");
                apiResponse.setData(null);
                return apiResponse;
            }
            else {
                apiResponse.setStatus(200);
                apiResponse.setMessage("Đủ điều kiện để mua khóa học");
                apiResponse.setData(users);
                return apiResponse;
            }
        }
        return apiResponse;
    }

    @Override
    public ApiResponse<Object> findUser(String username) {
        Users users = userRepository.findUserByUsernames(username);
        if (users != null){
            return Response(200, "Success !", users);
        }else{
            return Response(400, "Không tìm thấy tài khoản !", username);
        }
    }

    @Override
    public ApiResponse<Object> showCompletedCourse(CompletedDTO completedDTO) {

        // lấy thông tin user theo tên tài khoản
        Users users = userRepository.findUserByUsernames(completedDTO.getUsername());
        users.getId();

        CourseName courseName = courseNameRepository.showByIdUserAndCourseName(completedDTO.getCoursename(), users.getId());

        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setData(courseName);
        apiResponse.setMessage("Success !");
        apiResponse.setStatus(200);

        return apiResponse;
    }

    @Override
    public ApiResponse<Object> updateCompleted(UpdateCompletedDTO completedNew) {
        Users users = userRepository.findUserByUsernames(completedNew.getUsername());
        users.getId();

        // lấy ra để save thông tin mới
        CourseName courseName = courseNameRepository.showByIdUserAndCourseName(completedNew.getCoursename(), users.getId());

        courseName.setCompleted(completedNew.getIndexCompleted());

        courseNameRepository.save(courseName);


        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setData(courseName);
        apiResponse.setMessage("Success !");
        apiResponse.setStatus(200);

        return apiResponse;
    }
}
