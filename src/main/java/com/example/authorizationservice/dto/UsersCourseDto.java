package com.example.authorizationservice.dto;

import com.example.authorizationservice.entitys.CourseName;
import lombok.*;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsersCourseDto {
    private Long id;
    private String username;
    private String email;
    private String password;
    private String role;
    private String phone;
    private String avatarUrl;
    private Date createdAt;
    private List<CourseName> courseNames;
}
