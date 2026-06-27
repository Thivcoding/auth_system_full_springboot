package org.hokvanthiv.auth_system_full_springboot.service.impl;

import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.hokvanthiv.auth_system_full_springboot.service.EmailService;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender mailSender;

    @Override
    public void sendOtpEmail(
            String email,
            String otp
    ) {

        try {

            MimeMessage message =
                    mailSender.createMimeMessage();

            MimeMessageHelper helper =
                    new MimeMessageHelper(
                            message,
                            true,
                            "UTF-8"
                    );

            helper.setTo(email);

            helper.setSubject(
                    "Verify Your Email Address"
            );

            String html = """
                    
                    <!DOCTYPE html>
                    <html>
                    <head>
                        <meta charset="UTF-8">
                    </head>
                    <body style="
                        margin:0;
                        padding:0;
                        background:#f5f5f5;
                        font-family:Arial,sans-serif;
                    ">
                    
                    <table width="100%%"
                           cellpadding="0"
                           cellspacing="0">
                    
                    <tr>
                    <td align="center">
                    
                    <table width="600"
                           cellpadding="0"
                           cellspacing="0"
                           style="
                                background:white;
                                margin-top:30px;
                                border-radius:10px;
                                overflow:hidden;
                                box-shadow:
                                0 2px 8px rgba(0,0,0,.1);
                           ">
                    
                    <tr>
                    <td style="
                        background:#2563eb;
                        color:white;
                        text-align:center;
                        padding:30px;
                    ">
                    
                    <h1>
                        Hok Vanthiv System
                    </h1>
                    
                    </td>
                    </tr>
                    
                    <tr>
                    <td style="padding:40px">
                    
                    <h2>
                        Email Verification
                    </h2>
                    
                    <p>
                        Thank you for registering.
                    </p>
                    
                    <p>
                        Please use the OTP below
                        to verify your account.
                    </p>
                    
                    <div style="
                        text-align:center;
                        margin:30px 0;
                    ">
                    
                    <span style="
                        display:inline-block;
                        background:#2563eb;
                        color:white;
                        font-size:32px;
                        font-weight:bold;
                        letter-spacing:8px;
                        padding:20px 40px;
                        border-radius:8px;
                    ">
                        %s
                    </span>
                    
                    </div>
                    
                    <p>
                        This OTP will expire
                        in 5 minutes.
                    </p>
                    
                    <p>
                        If you didn't request this,
                        please ignore this email.
                    </p>
                    
                    </td>
                    </tr>
                    
                    <tr>
                    <td style="
                        background:#f3f4f6;
                        text-align:center;
                        padding:20px;
                        font-size:12px;
                        color:#666;
                    ">
                    
                    © 2026 Hok Vanthiv.
                    All rights reserved.
                    
                    </td>
                    </tr>
                    
                    </table>
                    
                    </td>
                    </tr>
                    
                    </table>
                    
                    </body>
                    </html>
                    
                    """.formatted(otp);

            helper.setText(html, true);

            mailSender.send(message);

        } catch (Exception e) {
            throw new RuntimeException(
                    "Failed to send email",
                    e
            );
        }
    }
}