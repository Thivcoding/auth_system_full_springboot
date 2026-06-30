package org.hokvanthiv.auth_system_full_springboot.service;

import org.hokvanthiv.auth_system_full_springboot.entity.User;

public interface UserService {

    User saveUser(User user);

    User findByEmail(String email);

    void enableUser(String email);

    User findOrCreateGoogleUser(String email, String name, String googleId);
}