package com.basespringboot.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class UserRequest {

    @NotBlank (message = "username is required")
    private String username;

    @NotBlank (message = "password is required")
    private String password;
}