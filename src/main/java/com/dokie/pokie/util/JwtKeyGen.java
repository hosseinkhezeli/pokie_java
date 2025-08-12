package com.dokie.pokie.util;

import java.security.SecureRandom;
import java.util.Base64;

public class JwtKeyGen {
    public static void main(String[] args) {
        byte[] key = new byte[64]; // 512 bits
        new SecureRandom().nextBytes(key);
        System.out.println(Base64.getEncoder().encodeToString(key));
    }
}