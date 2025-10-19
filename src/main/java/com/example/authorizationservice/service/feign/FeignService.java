package com.example.authorizationservice.service.feign;

import com.example.authorizationservice.config.feignConfig.OAuth2FeignRequestInterceptor;
import com.example.authorizationservice.dto.ApiResponse;
import com.example.authorizationservice.dto.CourseDTO;
import com.example.authorizationservice.util.Constant;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;


@FeignClient(name = Constant.COURSE_SERVICE, url = "localhost:9002/course-service", configuration = OAuth2FeignRequestInterceptor.class)
public interface FeignService {
    @PostMapping(path = "/course/findCourseByCourseName", headers = {"Content-Type=application/json", "Accept=application/json"})
    ApiResponse<CourseDTO> findCourseByCourseName(String courseName);

}

