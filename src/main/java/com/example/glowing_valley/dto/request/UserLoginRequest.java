package com.example.glowing_valley.dto.request;

import lombok.Data;

@Data
public class UserLoginRequest {
    private String email;

    private String password;
}
