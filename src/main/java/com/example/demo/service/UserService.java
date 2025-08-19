package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import com.example.demo.entity.UserEntity;

public interface UserService {
    UserEntity createUser(UserEntity user);
    Optional<UserEntity> findUser(long id);
    List<UserEntity> getAllUsers();
}
