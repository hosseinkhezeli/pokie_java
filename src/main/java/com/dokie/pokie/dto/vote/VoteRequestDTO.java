package com.dokie.pokie.dto.vote;

import lombok.Data;

@Data
public class VoteRequestDTO {
    private Integer voteValue;
    private Long userId;
}
