package org.hokvanthiv.auth_system_full_springboot.service;

public interface EmailService {

    void sendOtpEmail(String email, String otp);

}