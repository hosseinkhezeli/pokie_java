package com.dokie.pokie.dto.session;

import lombok.Data;

@Data
public class SessionRequestDTO {
    private String name;
    private Long ownerId;
}