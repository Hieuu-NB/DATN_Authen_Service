package com.example.authorizationservice.service;


import com.example.authorizationservice.dto.*;
import com.example.authorizationservice.entitys.Users;

import java.util.List;


public interface UserService {
    //    ResultDto register(UsersDto usersDto);
    ApiResponse<Object> register(UsersDto usersDto);

    ApiResponse<Users> addCourseForUser(UserCourseNameDTO userCourseName) throws Exception;
    ApiResponse<Users> showMyCourse(UsersDto usersDto);
    ApiResponse<List<Users>> showAllUser();
    ApiResponse<List<UsersCourseDto>> showAllUserAndCourse();
    ApiResponse<Users> editUser(Users users);
    ApiResponse<Users> deleteUserByUserName(String userName);
    ApiResponse<Object> editUserByUserName(UsersDto userName);
    ApiResponse<Object> listTotalCourseBuyed();
    ApiResponse<Object> listTeacher();
    ApiResponse<Object> checkUserHasCourse(UserCourseNameDTO usersDto) throws Exception;
    ApiResponse<Object> findUser(String username);
    ApiResponse<Object> showCompletedCourse(CompletedDTO completedDTO);
    ApiResponse<Object> updateCompleted(UpdateCompletedDTO completedNew);


}
