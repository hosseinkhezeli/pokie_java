package com.dokie.pokie.dto.session;

import lombok.Data;

@Data
public class JoinSessionRequestDTO {
    private Long userId;
    private Long sessionId;
}