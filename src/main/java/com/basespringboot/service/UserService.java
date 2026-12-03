package com.basespringboot.service;

import com.basespringboot.dto.UserRequest;
import com.basespringboot.dto.UserResponse;

public interface UserService {
    
    UserResponse createUser(UserRequest request);

    boolean login(String username, String password);
}