package com.example.authorizationservice.repository;

import com.example.authorizationservice.dto.CourseCountProjection;
import com.example.authorizationservice.dto.TotalCourseBuyed;
import com.example.authorizationservice.entitys.CourseName;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CourseNameRepository extends JpaRepository<CourseName, Long> {
    @Modifying
    @Transactional
    @Query(value = "\n" +
            "DELETE FROM course_name WHERE user_id = :id;\n", nativeQuery = true)
    void deleteCourseByUserId(Long id);


    @Query(value = "SELECT course_name, COUNT(*) AS total\n" +
            "FROM course_name\n" +
            "GROUP BY course_name;", nativeQuery = true)
    List<CourseCountProjection> countCoursesByName();


    @Query(value = "select * from course_name where user_id = :idUser and course_name = :courseName", nativeQuery = true)
    CourseName showByIdUserAndCourseName(String courseName, Long idUser);


}
