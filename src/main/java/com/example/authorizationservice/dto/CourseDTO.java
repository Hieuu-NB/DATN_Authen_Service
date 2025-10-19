package com.example.authorizationservice.dto;

import lombok.*;

@RequiredArgsConstructor
@Builder
@AllArgsConstructor
@Setter
@Getter
@Data
public class CourseDTO {
    private String course_name; // tên khóa học
    private String title;  // nội dung khóa học
    private String description; // đặc tả về khóa học
    private String avatarCourseUrl; // ảnh khóa học
    private String urlS3; // link xem trước demo 1 chút
    private String price;  // giá
    private String content;  // lọoại nội dung

}
