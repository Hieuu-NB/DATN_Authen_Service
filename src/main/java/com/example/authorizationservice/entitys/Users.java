package com.example.authorizationservice.entitys;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false, updatable = false)
    private Long id;

    @Column(name = "username", unique = true, nullable = false)
    private String username;

    @Column(name = "email", nullable = false)
    private String email;

    @Column(name = "password_hash", nullable = false, length = 1000000)
    private String passwordHash;

//    @Column(name = "role", nullable = false)
//    @Enumerated(EnumType.STRING)
//    private UserRole role;

    @Column(name = "phone")
    private String phone;

    @Column(name = "roles")
    private String role;
//
    @Column(name = "specialization", length = 1000000)
    private String specialization;

    @Column(name = "rating")
    private String rating;

    @Column(name = "courseCount")
    private String courseCount;

    @Column(name = "studentCount")
    private String studentCount;

    @Column(name = "bio", length = 100000)
    private String bio;
//
    @Column(name = "avatar_url", length = 1000000)
    private String avatarUrl;

    @Column(name = "created_at", updatable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt;


    @OneToMany(mappedBy = "users",cascade = CascadeType.ALL)
    @JsonIgnore
    private List<CourseName> courseNames;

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

    @PrePersist
    protected void onCreate() {
        createdAt = new Date();
    }
}
