package org.hokvanthiv.auth_system_full_springboot.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserResponse {

    private Long id;

    private String username;

    private String email;

    private String role;

    private Boolean enabled;
}