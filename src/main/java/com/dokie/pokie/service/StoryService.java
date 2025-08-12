package com.dokie.pokie.service;

import com.dokie.pokie.constant.enums.StoryStatus;
import com.dokie.pokie.dto.story.StoryRequestDTO;
import com.dokie.pokie.dto.story.StoryResponseDTO;
import com.dokie.pokie.exception.session.SessionNotFoundException;
import com.dokie.pokie.exception.story.StoryNotFoundException;
import com.dokie.pokie.model.Session;
import com.dokie.pokie.model.Story;
import com.dokie.pokie.repository.SessionRepository;
import com.dokie.pokie.repository.StoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StoryService {

    private final StoryRepository storyRepository;
    private final SessionRepository sessionRepository;

    @Transactional
    public StoryResponseDTO create(Long sessionId, StoryRequestDTO dto) {
        Session session = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new SessionNotFoundException("Session with ID " + sessionId + " not found"));

        int maxOrderIndex = storyRepository.findMaxOrderIndexBySessionId(sessionId);

        Story story = new Story();

        story.setTitle(dto.getTitle());
        story.setDescription(dto.getDescription());
        story.setStatus(StoryStatus.PENDING);
        story.setOrderIndex(maxOrderIndex + 1);
        story.setSession(session);

        storyRepository.save(story);

        return toDTO(story);
    }


    public List<StoryResponseDTO> getAllBySession(Long sessionId) {
        ensureSessionExists(sessionId);
        return storyRepository.findBySessionId(sessionId)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public StoryResponseDTO getById(Long storyId) {
        Story story = storyRepository.findById(storyId)
                .orElseThrow(() -> new StoryNotFoundException("Story with ID " + storyId + " not found in this session"));
        return toDTO(story);
    }


    public StoryResponseDTO update(Long storyId, StoryRequestDTO dto) {
        Story story = storyRepository.findById(storyId)
                .orElseThrow(() -> new StoryNotFoundException("Story with ID " + storyId + " not found in this session"));
        story.setTitle(dto.getTitle());
        story.setDescription(dto.getDescription());
        Story updated = storyRepository.save(story);
        return toDTO(updated);
    }

    public void delete(Long storyId) {
        Story story = storyRepository.findById(storyId)
                .orElseThrow(() -> new StoryNotFoundException("Story with ID " + storyId + " not found in this session"));
        storyRepository.delete(story);
    }

    @Transactional
    public StoryResponseDTO openNextStory(Long sessionId) {
        ensureSessionExists(sessionId);

        Optional<Story> alreadyOpen = storyRepository.findFirstBySessionIdAndStatusOrderByOrderIndexAsc(sessionId, StoryStatus.OPEN);
        if (alreadyOpen.isPresent()) {
            return toDTO(alreadyOpen.get());
        }

        Optional<Story> nextPending = storyRepository.findFirstBySessionIdAndStatusOrderByOrderIndexAsc(sessionId, StoryStatus.PENDING);
        Story story = nextPending.orElseThrow(() -> new IllegalStateException("No pending stories to open"));

        story.setStatus(StoryStatus.OPEN);
        storyRepository.save(story);
        return toDTO(story);
    }

    @Transactional
    public StoryResponseDTO openStory(Long storyId) {

        Story story = storyRepository.findById(storyId)
                .orElseThrow(() -> new StoryNotFoundException(
                        "Story with ID " + storyId + " not found in this session"));

        if (story.getStatus() != StoryStatus.PENDING) {
            throw new IllegalStateException("Only pending stories can be opened");
        }

        story.setStatus(StoryStatus.OPEN);
        storyRepository.save(story);
        return toDTO(story);
    }

    @Transactional
    public StoryResponseDTO revealStory(Long storyId) {
        Story story = storyRepository.findById(storyId)
                .orElseThrow(() -> new IllegalArgumentException("Story not found in session"));

        if (story.getStatus() != StoryStatus.OPEN) {
            throw new IllegalStateException("Can only reveal an OPEN story");
        }

        story.setStatus(StoryStatus.REVEALED);
        storyRepository.save(story);

        return toDTO(story);
    }

    @Transactional
    public StoryResponseDTO closeStory(Long storyId, String finalEstimate) {

        Story story = storyRepository.findById(storyId)
                .orElseThrow(() -> new IllegalArgumentException("Story not found in session"));

        if (story.getStatus() != StoryStatus.REVEALED) {
            throw new IllegalStateException("Can only close a REVEALED story");
        }

        story.setFinalEstimate(finalEstimate);
        story.setStatus(StoryStatus.CLOSED);
        storyRepository.save(story);

        // Automatically open next pending story, if any
        openNextStory(story.getSession().getId());

        return toDTO(story);
    }

    @Transactional
    public StoryResponseDTO skipStory(Long storyId) {
        Story story = storyRepository.findById(storyId)
                .orElseThrow(() -> new IllegalArgumentException("Story not found in session"));

        if (story.getStatus() == StoryStatus.CLOSED || story.getStatus() == StoryStatus.SKIPPED) {
            throw new IllegalStateException("Cannot skip a CLOSED or already SKIPPED story");
        }

        story.setStatus(StoryStatus.SKIPPED);
        storyRepository.save(story);

        // Automatically open next pending story, if any
        openNextStory(story.getSession().getId());

        return toDTO(story);
    }

    private StoryResponseDTO toDTO(Story story) {
        return new StoryResponseDTO(
                story.getId(),
                story.getTitle(),
                story.getDescription(),
                story.getStatus(),
                story.getFinalEstimate(),
                story.getCreatedAt(),
                story.getUpdatedAt(),
                story.getSession().getId()
        );
    }

    private void ensureSessionExists(Long sessionId) {
        if (!sessionRepository.existsById(sessionId)) {
            throw new SessionNotFoundException("Session with ID " + sessionId + " not found");
        }
    }
}
