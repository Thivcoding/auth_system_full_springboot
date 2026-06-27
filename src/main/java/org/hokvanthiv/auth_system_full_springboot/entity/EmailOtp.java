package org.hokvanthiv.auth_system_full_springboot.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hokvanthiv.auth_system_full_springboot.common.BaseEntity;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "email_otp")
public class EmailOtp extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email;

    private String otp;

    private Boolean verified;

    private LocalDateTime expireAt;

}