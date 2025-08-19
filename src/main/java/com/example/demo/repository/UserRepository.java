package com.example.demo.repository;

import org.apache.ibatis.annotations.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.entity.UserEntity;

import jakarta.transaction.Transactional;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    UserEntity findByNameOrEmail(String name, String email);

    @Query("SELECT u.name FROM UserEntity u WHERE u.id = :id")
    UserEntity findUserName (@Param("id") long id);

    @Modifying
    @Query("UPDATE UserEntity u SET u.name = :name")
    @Transactional
    int updateUserName(@Param("name") String name);
}
