package com.example.authorizationservice.dto;

import lombok.*;

@RequiredArgsConstructor
@Builder
@AllArgsConstructor
@Setter
@Getter
@Data
public class UpdateCompletedDTO {
    private String username; // tên tài khoản
    private String coursename;// tên khóa học
    private Long indexCompleted;// trình tự của khóa học mà người dùng đã học
}
