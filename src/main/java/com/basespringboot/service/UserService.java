package com.basespringboot.service;

import com.basespringboot.dto.LoginRequest;
import com.basespringboot.dto.UserRequest;
import com.basespringboot.dto.UserResponse;
import com.basespringboot.entity.User;

public interface UserService {
    UserResponse createUser(UserRequest request);
    
    User authenticate(LoginRequest request); 
}