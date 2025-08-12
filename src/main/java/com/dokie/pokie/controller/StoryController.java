package com.dokie.pokie.controller;

import com.dokie.pokie.constant.common.ApiRoutes;
import com.dokie.pokie.dto.common.ApiResponse;
import com.dokie.pokie.dto.story.StoryCloseRequestDTO;
import com.dokie.pokie.dto.story.StoryRequestDTO;
import com.dokie.pokie.dto.story.StoryResponseDTO;
import com.dokie.pokie.service.StoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(ApiRoutes.STORIES)
@RequiredArgsConstructor
public class StoryController {

    private final StoryService storyService;

    // ===== Basic Story CRUD Actions =====

    @GetMapping(ApiRoutes.SESSION_BY_ID)
    public ResponseEntity<ApiResponse<List<StoryResponseDTO>>> getAllStories(@PathVariable Long sessionId) {
        List<StoryResponseDTO> stories = storyService.getAllBySession(sessionId);
        return ResponseEntity.ok(new ApiResponse<>(200, "Stories fetched successfully", stories));
    }

    @PostMapping(ApiRoutes.SESSION_BY_ID)
    public ResponseEntity<ApiResponse<StoryResponseDTO>> createStory(@PathVariable Long sessionId, @RequestBody StoryRequestDTO dto) {
        StoryResponseDTO created = storyService.create(sessionId, dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(201, "Story created successfully", created));
    }

    @GetMapping(ApiRoutes.STORY_BY_ID)
    public ResponseEntity<ApiResponse<StoryResponseDTO>> getStoryById(@PathVariable Long storyId) {
        StoryResponseDTO story = storyService.getById(storyId);
        return ResponseEntity.ok(new ApiResponse<>(200, "Story fetched successfully", story));
    }

    @PutMapping(ApiRoutes.STORY_BY_ID)
    public ResponseEntity<ApiResponse<StoryResponseDTO>> updateStory(@PathVariable Long storyId, @RequestBody StoryRequestDTO dto) {
        StoryResponseDTO updated = storyService.update(storyId, dto);
        return ResponseEntity.ok(new ApiResponse<>(200, "Story updated successfully", updated));
    }

    @DeleteMapping(ApiRoutes.STORY_BY_ID)
    public ResponseEntity<Void> deleteStory(@PathVariable Long storyId) {
        storyService.delete(storyId);
        return ResponseEntity.noContent().build();
    }

    // ===== Story Lifecycle Actions =====

    @PatchMapping(ApiRoutes.STORY_OPEN_NEXT)
    public ResponseEntity<ApiResponse<StoryResponseDTO>> openNextStory(@PathVariable Long sessionId) {
        StoryResponseDTO opened = storyService.openNextStory(sessionId);
        return ResponseEntity.ok(new ApiResponse<>(200, "Next story opened successfully", opened));
    }

    @PatchMapping(ApiRoutes.STORY_OPEN)
    public ResponseEntity<ApiResponse<StoryResponseDTO>> openStory(
            @PathVariable Long storyId) {
        StoryResponseDTO opened = storyService.openStory(storyId);
        return ResponseEntity.ok(new ApiResponse<>(200, "Story opened successfully", opened));
    }

    @PatchMapping(ApiRoutes.STORY_REVEAL)
    public ResponseEntity<ApiResponse<StoryResponseDTO>> revealStory(
            @PathVariable Long storyId) {
        StoryResponseDTO updated = storyService.revealStory(storyId);
        return ResponseEntity.ok(new ApiResponse<>(200, "Story votes revealed", updated));
    }

    @PatchMapping(ApiRoutes.STORY_CLOSE)
    public ResponseEntity<ApiResponse<StoryResponseDTO>> closeStory(

            @PathVariable Long storyId,
            @RequestBody StoryCloseRequestDTO dto) {

        StoryResponseDTO closed = storyService.closeStory(storyId, dto.getFinalEstimate());
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(200, "Story closed successfully", closed));
    }

    @PatchMapping(ApiRoutes.STORY_SKIP)
    public ResponseEntity<ApiResponse<StoryResponseDTO>> skipStory(
            @PathVariable Long storyId) {
        StoryResponseDTO updated = storyService.skipStory(storyId);
        return ResponseEntity.ok(new ApiResponse<>(200, "Story skipped", updated));
    }
}
