package com.dokie.pokie.constant.enums;

public enum StoryStatus {
    PENDING,   // Created, voting not started
    OPEN,      // Voting is active
    REVEALED,  // Votes revealed, final estimation done
    CLOSED,    // Story is closed, no further actions allowed
    SKIPPED    // Story skipped, no voting
}