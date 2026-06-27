package org.hokvanthiv.auth_system_full_springboot.controller;

import lombok.RequiredArgsConstructor;

import org.hokvanthiv.auth_system_full_springboot.common.ApiResponse;
import org.hokvanthiv.auth_system_full_springboot.mapper.UserMapper;
import org.hokvanthiv.auth_system_full_springboot.repository.UserRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @GetMapping("/users")
    public ApiResponse<?> getAllUsers() {

        return ApiResponse.builder()
                .success(true)
                .message("All users fetched")
                .data(
                        userRepository.findAll()
                                .stream()
                                .map(userMapper::toResponse)
                                .toList()
                )
                .build();
    }
}