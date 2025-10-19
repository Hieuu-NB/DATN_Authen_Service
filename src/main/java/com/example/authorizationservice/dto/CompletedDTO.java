package com.example.authorizationservice.dto;

import lombok.*;

@RequiredArgsConstructor
@Builder
@AllArgsConstructor
@Setter
@Getter
@Data
public class CompletedDTO {
    private String username; // tên tài khoản
    private String coursename;// tên khóa học
}
