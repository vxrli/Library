package com.basespringboot.service;

import com.basespringboot.dto.LoginRequest;
import com.basespringboot.dto.LoginResponse;
import com.basespringboot.dto.UserRequest;
import com.basespringboot.dto.UserResponse;

public interface UserService {
    
    UserResponse createUser(UserRequest request);

    LoginResponse authenticate(LoginRequest request);
}