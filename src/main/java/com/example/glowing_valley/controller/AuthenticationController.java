package com.example.glowing_valley.controller;

import com.example.glowing_valley.document.User;
import com.example.glowing_valley.dto.request.UserLoginRequest;
import com.example.glowing_valley.dto.request.UserRegisterRequest;
import com.example.glowing_valley.dto.response.UserLoginResponse;
import com.example.glowing_valley.service.AuthenticationService;
import com.example.glowing_valley.service.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import javax.sound.midi.Soundbank;

@RequestMapping("/auth")
@RestController
public class AuthenticationController {
    private final JwtService jwtService;

    private final AuthenticationService authenticationService;

    public AuthenticationController(JwtService jwtService, AuthenticationService authenticationService) {
        this.jwtService = jwtService;
        this.authenticationService = authenticationService;
    }


    @GetMapping("/test")
    public String test(){
        System.out.println("Hello from test");
        return "OK";
    }

    @PostMapping("/signup")
    public User register(@RequestBody UserRegisterRequest registerUserDto) {
        System.out.println("singup user dto " + registerUserDto + "  ====== ");
        User registeredUser = authenticationService.signup(registerUserDto);
        System.out.println("registered user  " + registeredUser + "  ====== ");
//        return ResponseEntity.ok(registeredUser);
        return registeredUser;
    }

    @PostMapping("/login")
    public ResponseEntity<UserLoginResponse> authenticate(@RequestBody UserLoginRequest loginUserDto) {
        User authenticatedUser = authenticationService.authenticate(loginUserDto);

        String jwtToken = jwtService.generateToken((UserDetails) authenticatedUser);

        UserLoginResponse loginResponse = new UserLoginResponse();

        loginResponse.setToken(jwtToken);
        loginResponse.setExpiresIn(jwtService.getExpirationTime());

        return ResponseEntity.ok(loginResponse);
    }
}
