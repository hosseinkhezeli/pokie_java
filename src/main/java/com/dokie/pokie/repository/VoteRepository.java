package com.dokie.pokie.repository;

import com.dokie.pokie.model.Vote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VoteRepository extends JpaRepository<Vote, Long> {
    Optional<Vote> findByStoryIdAndUserId(Long storyId, Long userId);

    List<Vote> findAllByStoryId(Long storyId);
}
