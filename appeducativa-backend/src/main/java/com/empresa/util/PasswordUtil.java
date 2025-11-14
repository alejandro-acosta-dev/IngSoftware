package com.empresa.util;

import org.mindrot.jbcrypt.BCrypt;

import com.empresa.config.Config;

public class PasswordUtil {
    private static final int ROUNDS = Integer.parseInt(Config.get("bcrypt.rounds", "12"));

    public static String hashPassword(String plain) {
        String salt = BCrypt.gensalt(ROUNDS);
        return BCrypt.hashpw(plain, salt);
    }

    public static boolean checkPassword(String plain, String hashed) {
        if (plain == null || hashed == null) return false;
        try {
            return BCrypt.checkpw(plain, hashed);
        } catch (IllegalArgumentException e) { 
            return false;
        }
    }
}