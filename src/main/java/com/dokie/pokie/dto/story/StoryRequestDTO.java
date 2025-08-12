package com.dokie.pokie.dto.story;

import lombok.Data;

@Data
public class StoryRequestDTO {
    private String title;
    private String description;
    private Long sessionId;
}
