package com.dokie.pokie.controller;


import com.dokie.pokie.constant.common.ApiRoutes;
import com.dokie.pokie.dto.common.ApiResponse;
import com.dokie.pokie.dto.vote.VoteRequestDTO;
import com.dokie.pokie.dto.vote.VoteResponseDTO;
import com.dokie.pokie.service.VoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(ApiRoutes.VOTES)
@RequiredArgsConstructor
public class VoteController {

    private final VoteService voteService;

    @PostMapping
    public ResponseEntity<ApiResponse<VoteResponseDTO>> submitVote(
            @PathVariable Long sessionId,
            @PathVariable Long storyId,
            @RequestBody VoteRequestDTO voteRequestDTO) {

        VoteResponseDTO response = voteService.submitVote(sessionId, storyId, voteRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(201, "Vote submitted successfully", response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<VoteResponseDTO>>> getVotesForStory(
            @PathVariable Long sessionId,
            @PathVariable Long storyId) {

        List<VoteResponseDTO> votes = voteService.getVotesForStory(storyId);
        return ResponseEntity.ok(new ApiResponse<>(200, "Votes fetched successfully", votes));
    }
}

