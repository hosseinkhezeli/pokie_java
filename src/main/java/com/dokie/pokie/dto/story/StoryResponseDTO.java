package com.dokie.pokie.dto.story;

import com.dokie.pokie.constant.enums.StoryStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Instant;

@Data
@AllArgsConstructor
public class StoryResponseDTO {
    private Long id;
    private String title;
    private String description;
    private StoryStatus status;
    private String finalEstimate;
    private Instant createdAt;
    private Instant updatedAt;
    private Long sessionId; // just the ID now, no full session info
}
