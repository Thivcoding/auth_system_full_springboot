package org.hokvanthiv.auth_system_full_springboot.service.impl;

import lombok.RequiredArgsConstructor;

import org.hokvanthiv.auth_system_full_springboot.entity.EmailOtp;
import org.hokvanthiv.auth_system_full_springboot.repository.OtpRepository;
import org.hokvanthiv.auth_system_full_springboot.service.OtpService;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class OtpServiceImpl implements OtpService {

    private final OtpRepository otpRepository;

    // GENERATE OTP
    @Override
    public String generateOtp() {
        return String.valueOf(new Random().nextInt(900000) + 100000);
    }

    // SAVE OTP
    @Override
    public void saveOtp(String email, String otp) {

        EmailOtp entity = EmailOtp.builder()
                .email(email)
                .otp(otp)
                .verified(false)
                .expireAt(LocalDateTime.now().plusMinutes(5))
                .build();

        otpRepository.save(entity);
    }

    // VERIFY OTP
    @Override
    public boolean verifyOtp(String email, String otp) {

        Optional<EmailOtp> optional = otpRepository.findByEmail(email);

        if (optional.isEmpty()) {
            return false;
        }

        EmailOtp data = optional.get();

        if (Boolean.TRUE.equals(data.getVerified())) {
            return false;
        }

        if (data.getExpireAt().isBefore(LocalDateTime.now())) {
            return false;
        }

        if (!data.getOtp().equals(otp)) {
            return false;
        }

        data.setVerified(true);
        otpRepository.save(data);

        // DELETE AFTER SUCCESS (IMPORTANT)
        otpRepository.delete(data);

        return true;
    }

    // DELETE OTP
    @Override
    public void deleteOtp(String email) {
        otpRepository.deleteByEmail(email);
    }
}