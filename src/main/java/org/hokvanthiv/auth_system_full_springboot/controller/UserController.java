package org.hokvanthiv.auth_system_full_springboot.controller;

import lombok.RequiredArgsConstructor;

import org.hokvanthiv.auth_system_full_springboot.common.ApiResponse;
import org.hokvanthiv.auth_system_full_springboot.mapper.UserMapper;
import org.hokvanthiv.auth_system_full_springboot.repository.UserRepository;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @GetMapping("/profile")
    public ApiResponse<?> profile(Authentication authentication) {

        String email = authentication.getName();

        var user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return ApiResponse.builder()
                .success(true)
                .message("User profile fetched")
                .data(userMapper.toResponse(user))
                .build();
    }

    @GetMapping("/test")
    public  String test(){
        return  "Test";
    }
}