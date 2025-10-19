package com.example.authorizationservice.dto;

import lombok.*;

import java.util.Date;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsersDto {

    private Long id;
    private String username;
    private String email;
    private String password;
    private String role;
    private String phone;
    private String avatarUrl;
    private Date createdAt;

}
