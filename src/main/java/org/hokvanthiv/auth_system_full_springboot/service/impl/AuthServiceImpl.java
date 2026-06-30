package org.hokvanthiv.auth_system_full_springboot.service.impl;

import lombok.RequiredArgsConstructor;

import org.hokvanthiv.auth_system_full_springboot.dto.request.*;
import org.hokvanthiv.auth_system_full_springboot.dto.response.AuthResponse;
import org.hokvanthiv.auth_system_full_springboot.entity.User;
import org.hokvanthiv.auth_system_full_springboot.entity.Role;

import org.hokvanthiv.auth_system_full_springboot.mapper.AuthMapper;
import org.hokvanthiv.auth_system_full_springboot.mapper.UserMapper;

import org.hokvanthiv.auth_system_full_springboot.security.CustomUserDetails;
import org.hokvanthiv.auth_system_full_springboot.security.JwtService;

import org.hokvanthiv.auth_system_full_springboot.service.*;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserService userService;
    private final OtpService otpService;
    private final EmailService emailService;
    private final JwtService jwtService;

    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    private final UserMapper userMapper;
    private final AuthMapper authMapper;

    // =========================
    // REGISTER
    // =========================
    @Override
    public String register(RegisterRequest request) {

        // 1. Generate OTP
        String otp = otpService.generateOtp();

        // 2. Map DTO -> Entity
        User user = userMapper.toEntity(request);

        // 3. Set business logic
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.USER);
        user.setEnabled(false);

        // 4. Save user
        userService.saveUser(user);

        // 5. Save OTP + send email
        otpService.saveOtp(request.getEmail(), otp);
        emailService.sendOtpEmail(request.getEmail(), otp);

        return "OTP sent to email";
    }

    // =========================
    // VERIFY OTP
    // =========================
    @Override
    public String verifyOtp(VerifyOtpRequest request) {

        boolean valid = otpService.verifyOtp(
                request.getEmail(),
                request.getOtp()
        );

        if (!valid) {
            throw new RuntimeException("Invalid OTP");
        }

        // enable account
        userService.enableUser(request.getEmail());

        // optional: delete OTP after success
        otpService.deleteOtp(request.getEmail());

        return "Account verified successfully";
    }

    // =========================
    // LOGIN
    // =========================
    @Override
    public AuthResponse login(LoginRequest request) {

        // authenticate user
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        // get user from DB
        User user = userService.findByEmail(request.getEmail());

        // generate JWT
        String token = jwtService.generateToken(
                new org.springframework.security.core.userdetails.User(
                        user.getEmail(),
                        user.getPassword(),
                        List.of(
                                new SimpleGrantedAuthority(user.getRole().name())
                        )
                )
        );

        return authMapper.toAuthResponse(token, null);
    }

    // =========================
    // FORGOT PASSWORD
    // =========================
    @Override
    public String forgotPassword(ForgotPasswordRequest request) {

        String otp = otpService.generateOtp();

        otpService.saveOtp(request.getEmail(), otp);
        emailService.sendOtpEmail(request.getEmail(), otp);

        return "OTP sent for password reset";
    }

    // =========================
    // RESET PASSWORD
    // =========================
    @Override
    public String resetPassword(ResetPasswordRequest request) {

        boolean valid = otpService.verifyOtp(
                request.getEmail(),
                request.getOtp()
        );

        if (!valid) {
            throw new RuntimeException("Invalid OTP");
        }

        User user = userService.findByEmail(request.getEmail());

        user.setPassword(passwordEncoder.encode(request.getNewPassword()));

        userService.saveUser(user);

        // delete OTP after use (IMPORTANT)
        otpService.deleteOtp(request.getEmail());

        return "Password reset successful";
    }

}