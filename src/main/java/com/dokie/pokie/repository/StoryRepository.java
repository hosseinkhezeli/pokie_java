package com.dokie.pokie.repository;

import com.dokie.pokie.constant.enums.StoryStatus;
import com.dokie.pokie.model.Story;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StoryRepository extends JpaRepository<Story, Long> {
    List<Story> findBySessionId(Long sessionId);

    //check the existent of the story in the session
    boolean existsByIdAndSessionId(Long id, Long sessionId);

    //delete the story by its id and session id
    void deleteByIdAndSessionId(Long id, Long sessionId);

    //find the highest order index for a session
    @Query("SELECT COALESCE(MAX(s.orderIndex),0) FROM Story s WHERE s.session.id= :sessionId")
    int findMaxOrderIndexBySessionId(Long sessionId);

    //get the first story in queue with a specific status
    Optional<Story> findFirstBySessionIdAndStatusOrderByOrderIndexAsc(Long sessionId, StoryStatus status);
}
