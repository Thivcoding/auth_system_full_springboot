package org.hokvanthiv.auth_system_full_springboot.repository;

import org.hokvanthiv.auth_system_full_springboot.entity.RefreshToken;
import org.hokvanthiv.auth_system_full_springboot.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RefreshTokenRepository
        extends JpaRepository<RefreshToken, Long> {

    Optional<RefreshToken> findByToken(String token);

    Optional<RefreshToken> findByUser(User user);

    void deleteByUser(User user);
}