package com.example.authorizationservice.dto;

import lombok.*;
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserCourseNameDTO {
    private String username;
    private String course_name;
}
