package com.dokie.pokie.service;

import com.dokie.pokie.dto.user.UserResponseDTO;
import com.dokie.pokie.dto.vote.VoteRequestDTO;
import com.dokie.pokie.dto.vote.VoteResponseDTO;
import com.dokie.pokie.exception.story.StoryNotFoundException;
import com.dokie.pokie.exception.user.UserNotFoundException;
import com.dokie.pokie.model.Story;
import com.dokie.pokie.model.User;
import com.dokie.pokie.model.Vote;
import com.dokie.pokie.repository.StoryRepository;
import com.dokie.pokie.repository.UserRepository;
import com.dokie.pokie.repository.VoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VoteService {

    private final VoteRepository voteRepository;
    private final StoryRepository storyRepository;
    private final UserRepository userRepository;

    public VoteResponseDTO submitVote(Long sessionId, Long storyId, VoteRequestDTO dto) {
        // Validate story exists and belongs to session
        Story story = storyRepository.findById(storyId)
                .filter(s -> s.getSession().getId().equals(sessionId))
                .orElseThrow(() -> new StoryNotFoundException("Story not found in the session"));

        // TODO: Check if story is open for voting here (status check etc.)

        // Validate user exists and belongs to session (optional, based on your auth)
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        // Check existing vote for this story and user
        Vote vote = voteRepository.findByStoryIdAndUserId(storyId, user.getId())
                .orElse(new Vote());

        vote.setStory(story);
        vote.setUser(user);
        vote.setVoteValue(dto.getVoteValue());

        Vote saved = voteRepository.save(vote);
        UserResponseDTO voterDto = new UserResponseDTO(user.getId(), user.getEmail(), user.getFullName());
        return new VoteResponseDTO(saved.getId(), saved.getVoteValue(), voterDto);
    }

    public List<VoteResponseDTO> getVotesForStory(Long storyId) {
        List<Vote> votes = voteRepository.findAllByStoryId(storyId);
        return votes.stream()
                .map(v -> new VoteResponseDTO(
                        v.getId(),
                        v.getVoteValue(),
                        new UserResponseDTO(v.getUser().getId(), v.getUser().getEmail(), v.getUser().getFullName())
                ))
                .collect(Collectors.toList());
    }

}
