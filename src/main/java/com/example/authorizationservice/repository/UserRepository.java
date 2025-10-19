package com.example.authorizationservice.repository;

import com.example.authorizationservice.entitys.Users;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<Users, Long> {

    @Query(value = "SELECT * FROM users c\n" +
            "      LEFT JOIN course_name r ON c.id = r.user_id\n" +
            "            WHERE c.username = :username", nativeQuery = true)
    Users findUserByUsername(String username);


    // chỉ tìm ra user chứ không show ra các khóa học có liên quan
    @Query(value = "select * from users \n" +
            "where username = :username" , nativeQuery = true)
    Users findUserByUsernames(String username);


    @Query(value = "select * from users\n" +
            "where username = :username and email = :email", nativeQuery = true)
    Users findUserByUsernameAndEmail(String username,String email);

    @Query(value = "SELECT * FROM users c\n" +
            "LEFT JOIN course_name r ON c.id = r.user_id", nativeQuery = true)
    List<Users> showAllUserAndCourse();

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM users WHERE id = :id;", nativeQuery = true)
    void deleteUserByUserName(Long id);


}
