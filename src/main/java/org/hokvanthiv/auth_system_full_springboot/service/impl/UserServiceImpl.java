package org.hokvanthiv.auth_system_full_springboot.service.impl;

import lombok.RequiredArgsConstructor;
import org.hokvanthiv.auth_system_full_springboot.entity.Role;
import org.hokvanthiv.auth_system_full_springboot.entity.User;
import org.hokvanthiv.auth_system_full_springboot.repository.UserRepository;
import org.hokvanthiv.auth_system_full_springboot.service.UserService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public User findByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));
    }

    @Override
    public void enableUser(String email) {

        User user = findByEmail(email);
        user.setEnabled(true);
        userRepository.save(user);
    }

    @Override
    public User findOrCreateGoogleUser(String email, String name, String googleId) {

        return userRepository.findByEmail(email)
                .map(user -> {
                    user.setProvider("GOOGLE");
                    user.setProviderId(googleId);
                    return userRepository.save(user);
                })
                .orElseGet(() -> {
                    User newUser = new User();
                    newUser.setEmail(email);
                    newUser.setUsername(name);
                    newUser.setProvider("GOOGLE");
                    newUser.setProviderId(googleId);
                    newUser.setRole(Role.USER);
                    newUser.setEnabled(true);

                    return userRepository.save(newUser);
                });
    }
}