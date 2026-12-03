package com.basespringboot.controller;

import com.basespringboot.dto.UserRequest;
import com.basespringboot.dto.UserResponse;
import com.basespringboot.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse register(@RequestBody UserRequest request) {
        return userService.createUser(request);
    }

    @PostMapping("/login")
    public String login(@RequestBody UserRequest request) {
        boolean isAuthenticated = userService.login(request.getUsername(), request.getPassword());
        
        if (isAuthenticated) {
            return "Login successful";
        } else {
            throw new RuntimeException("Invalid credentials (401)");
        }
    }
}