package com.dokie.pokie.dto.session;

import com.dokie.pokie.dto.user.UserResponseDTO;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Instant;

@Data
@AllArgsConstructor
public class SessionResponseDTO {
    private Long id;
    private String name;
    private boolean active;
    private Instant createdAt;
    private Instant updatedAt;
    private UserResponseDTO owner;
}