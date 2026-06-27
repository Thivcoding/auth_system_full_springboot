package org.hokvanthiv.auth_system_full_springboot.security;

import lombok.RequiredArgsConstructor;
import org.hokvanthiv.auth_system_full_springboot.entity.User;
import org.hokvanthiv.auth_system_full_springboot.repository.UserRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService
        implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(
            String email
    ) throws UsernameNotFoundException {

        User user = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException(
                                "User not found"
                        ));

        return new CustomUserDetails(user);
    }
}