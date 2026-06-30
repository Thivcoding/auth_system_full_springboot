package org.hokvanthiv.auth_system_full_springboot.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.hokvanthiv.auth_system_full_springboot.entity.User;
import org.hokvanthiv.auth_system_full_springboot.security.CustomUserDetails;
import org.hokvanthiv.auth_system_full_springboot.security.JwtService;
import org.hokvanthiv.auth_system_full_springboot.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;

import java.io.IOException;

@RequiredArgsConstructor
public class OAuth2LoginSuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    private final UserService userService;
    private final JwtService jwtService;

    @Override
    public void onAuthenticationSuccess(
            HttpServletRequest request,
            HttpServletResponse response,
            Authentication authentication
    ) throws IOException {

        // =========================
        // 1. GET GOOGLE USER INFO
        // =========================
        OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();

        String email = oAuth2User.getAttribute("email");
        String name = oAuth2User.getAttribute("name");
        String googleId = oAuth2User.getAttribute("sub");

        // =========================
        // 2. FIND OR CREATE USER
        // =========================
        User user = userService.findOrCreateGoogleUser(
                email,
                name,
                googleId
        );

        // =========================
        // 3. GENERATE JWT
        // =========================
        String accessToken = jwtService.generateToken(
                new CustomUserDetails(user)
        );

        // =========================
        // 4. REDIRECT TO REACT
        // =========================
        String redirectUrl =
                "http://localhost:5173/oauth-success?token=" + accessToken;

        getRedirectStrategy().sendRedirect(
                request,
                response,
                redirectUrl
        );
    }
}