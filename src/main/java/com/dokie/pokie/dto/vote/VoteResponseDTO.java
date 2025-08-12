package com.dokie.pokie.dto.vote;

import com.dokie.pokie.dto.user.UserResponseDTO;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class VoteResponseDTO {
    private Long id;
    private Integer voteValue;
    private UserResponseDTO voter;
}
