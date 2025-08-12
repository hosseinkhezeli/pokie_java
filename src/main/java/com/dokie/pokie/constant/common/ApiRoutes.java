package com.dokie.pokie.constant.common;

public class ApiRoutes {

    public static final String BASE = "/api";
    public static final String BY_ID = "/{id}";

    public static final String AUTH = BASE + "/auth";
    public static final String LOGIN = "/login";
    public static final String SIGNUP = "/signup";

    public static final String USERS = BASE + "/user";
    public static final String SESSIONS = BASE + "/session";
    public static final String SESSION_BY_ID = "/{sessionId}";
    public static final String JOIN_SESSIONS = "/{sessionId}/join/{userId}";

    public static final String STORIES = BASE + "/story";
    public static final String STORY_BY_ID = "/{storyId}";

    public static final String STORY_OPEN = STORY_BY_ID + "/open";
    public static final String STORY_REVEAL = STORY_BY_ID + "/reveal";
    public static final String STORY_CLOSE = STORY_BY_ID + "/close";
    public static final String STORY_SKIP = STORY_BY_ID + "/skip";
    public static final String STORY_OPEN_NEXT = SESSION_BY_ID + "/next/open";

    public static final String VOTES = STORIES + "/{storyId}/vote";
}
