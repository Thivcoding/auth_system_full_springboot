package org.hokvanthiv.auth_system_full_springboot.service;

import org.hokvanthiv.auth_system_full_springboot.dto.request.*;
import org.hokvanthiv.auth_system_full_springboot.dto.response.AuthResponse;
import org.hokvanthiv.auth_system_full_springboot.entity.User;

public interface AuthService {

    String register(RegisterRequest request);

    String verifyOtp(VerifyOtpRequest request);

    AuthResponse login(LoginRequest request);

    String forgotPassword(ForgotPasswordRequest request);

    String resetPassword(ResetPasswordRequest request);

}