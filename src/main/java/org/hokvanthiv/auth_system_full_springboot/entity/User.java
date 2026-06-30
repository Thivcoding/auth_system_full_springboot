package org.hokvanthiv.auth_system_full_springboot.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hokvanthiv.auth_system_full_springboot.common.BaseEntity;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "users")
public class User extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    @Column(unique = true)
    private String email;

    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;

    private Boolean enabled;

    private String provider;

    private String providerId;

}