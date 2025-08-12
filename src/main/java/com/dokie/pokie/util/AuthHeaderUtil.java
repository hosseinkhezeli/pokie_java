package com.dokie.pokie.util;

import jakarta.servlet.http.HttpServletRequest;

public final class AuthHeaderUtil {
    private AuthHeaderUtil() {}

    public static String extractToken(HttpServletRequest req) {
        String auth = req.getHeader("Authorization");
        if (auth == null || !auth.startsWith("Bearer ")) return null;
        return auth.substring(7);
    }
}
