package com.example.auth.controller;

import com.example.auth.dto.*;
import com.example.auth.entity.AppUser;
import com.example.auth.service.AuthService;
import org.springframework.web.bind.annotation.*;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/signup")
    public String register(@RequestBody SignupRequest request) {
        authService.register(request);
        return "User registered";
    }
    @GetMapping("/users")
    public List<AppUser> getUsers()
    {
        List<AppUser> appuser=authService.getUsers();
        return appuser;
    }
    @GetMapping("/profile")
    public String profile() {
        return "You are authenticated!";
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
