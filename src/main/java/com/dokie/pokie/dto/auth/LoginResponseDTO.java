package com.dokie.pokie.dto.auth;

import lombok.Data;

@Data
public class LoginResponseDTO {
    private final String token;
    private final String email;
    private final String fullName;
}
