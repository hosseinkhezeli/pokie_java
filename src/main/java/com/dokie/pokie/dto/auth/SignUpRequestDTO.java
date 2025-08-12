package com.dokie.pokie.dto.auth;

import lombok.Data;

@Data
public class SignUpRequestDTO {
    private String email;
    private String fullName;
    private String password;
}