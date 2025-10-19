package com.example.authorizationservice.controller;

import com.example.authorizationservice.dto.*;
import com.example.authorizationservice.entitys.Users;
import com.example.authorizationservice.service.UserDetailsCustom;
import com.example.authorizationservice.service.UserService;
import com.example.authorizationservice.util.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/authorization-service")
@RequiredArgsConstructor
public class AuthController {
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManagerBuilder authenticationManagerBuilder;
    private final UserDetailsCustom userDetailsCustom;

    private final JwtUtils jwtUtils;
    private final UserService userService;

    @PostMapping("/login")
    public ApiResponse<AuthResponse> login(@RequestBody UsersLoginDto users) {
        // boc tài khoản mật kaaruu của đầu vào
        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(users.getUsername(), users.getPassword());
        // xác thực người dùng, cần viết hàm loadUserByUsername
        Authentication authentication = authenticationManagerBuilder.getObject().authenticate(authenticationToken);
        UserDetails userDetails = userDetailsCustom.loadUserByUsername(users.getUsername());

        String token = this.jwtUtils.generateAccessToken(userDetails);
        //khi login
        // set thông tin người dùng vào context ( có thể sử dụng sau này )
        SecurityContextHolder.getContext().setAuthentication(authentication);

        AuthResponse authResponse = new AuthResponse();
        authResponse.setAccessToken(token);
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setData(authResponse);
        apiResponse.setMessage("Success !");
        apiResponse.setStatus(200);
        return apiResponse;
    }

    @PostMapping("/register")
    public ApiResponse<Object> register(@RequestBody UsersDto usersDto) {
        return userService.register(usersDto);
    }


    @PostMapping("/add-course-for-user")
    public ApiResponse<Users> addCourseForUser(@RequestBody UserCourseNameDTO usersDto) throws Exception {
        return userService.addCourseForUser(usersDto);
    }

    @PostMapping("/show-completed-course")
    public ApiResponse<Object> showCompoletedCourse(@RequestBody CompletedDTO completedDTO) throws Exception {
        return userService.showCompletedCourse(completedDTO);
    }

    @PostMapping("/update-completed-course")
    public ApiResponse<Object> updateCompletedCourse(@RequestBody UpdateCompletedDTO updateCompletedDTO) throws Exception {
        return userService.updateCompleted(updateCompletedDTO);
    }


    @PostMapping("/show-my-course")
    public ApiResponse<Users> showMyCourse(@RequestBody UsersDto usersDto) throws Exception {
        return userService.showMyCourse(usersDto);
    }

    @GetMapping("/show-all-user")
    public ApiResponse<List<Users>> showAllUser() throws Exception {
        return userService.showAllUser();
    }

    @GetMapping("/show-all-user-and-course")
    public ApiResponse<List<UsersCourseDto>> showAllUserAndCourse() throws Exception {
        return userService.showAllUserAndCourse();
    }

//    @GetMapping("/edit-user")
//    public ApiResponse<List<Users>> editUser(Users users) throws Exception {
//        return userService.editUser(users);
//    }

    @PostMapping("/delete-user-by-username/{username}")
    public ApiResponse<Users> deleteUserByUserName(@PathVariable String username) {
        return userService.deleteUserByUserName(username);
    }

    @PostMapping("/edit-user-by-username")
    public ApiResponse<Object> deleteUserByUserName(@RequestBody UsersDto username) {
        return userService.editUserByUserName(username);
    }

    @PostMapping("/total-course-buyed")
    public ApiResponse<Object> listTotalCourseBuyed() {
        return userService.listTotalCourseBuyed();
    }

    @GetMapping("/list-teacher") // api danh sach teacher
    public ApiResponse<Object> listTeacher() {
        return userService.listTeacher();
    }

    @PostMapping("/info-user") // api danh sach teacher
    public ApiResponse<Object> infoUser(@RequestBody String username) {
        return userService.findUser(username);
    }

    @PostMapping("/check-user-has-course") // api danh sach teacher
    public ApiResponse<Object> checkUserHasCourse(@RequestBody UserCourseNameDTO usersDto) throws Exception {
        return userService.checkUserHasCourse(usersDto);
    }





}
