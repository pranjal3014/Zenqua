package com.springboot.service;

import java.util.List;

import com.springboot.dto.LoginRequest;
import com.springboot.dto.RegisterRequest;
import com.springboot.entity.User;

public interface UserService {

    User register(RegisterRequest request);

    List<User> getAllUsers();

    User getUserById(Integer id);
}