package com.example.authorizationservice.entitys;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;


@Entity
@Table(name = "course_name")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourseName { // table này để hiêển thị khóa học mà nguười dùng đã mua, hiển thị theo tên khóa học
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long courseNameId;
    private Long completed= 1L; // thứ tự bải học mà người dùng đã học được, ban đầu là 1
    @Column(nullable = false)
    private String courseName;
    @ManyToOne()
    @JoinColumn(name = "user_id", nullable = false,referencedColumnName = "id")
    @JsonBackReference
    private Users users;



//
//    many
//    @ManyToOne
//    @JoinColumn(name = "course_id" ,nullable = false,referencedColumnName = "id") // cột cart_id góống cột cartId bên cart
//    @JsonBackReference
//    private CourseDetail courseDetail;
//
//    one
//    @OneToMany(mappedBy = "courseDetail",cascade = CascadeType.ALL)
//    @JsonManagedReference
//    private List<ReviewsCourse> reviews;
}
