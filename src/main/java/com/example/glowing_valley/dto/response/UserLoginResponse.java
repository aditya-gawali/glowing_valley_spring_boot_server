package com.example.glowing_valley.dto.response;

import lombok.Data;

@Data
public class UserLoginResponse {
    private String token;

    private long expiresIn;

}
