package utils;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/** Passwords are never stored as plain text: only a SHA-256 hash (salted with the student ID) is saved. */
public final class PasswordUtil {

    private PasswordUtil() { }

    public static String hash(String studentId, String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            String salted = studentId.trim().toLowerCase() + ":" + password;
            byte[] bytes = digest.digest(salted.getBytes(StandardCharsets.UTF_8));
            StringBuilder hex = new StringBuilder();
            for (byte b : bytes) hex.append(String.format("%02x", b));
            return hex.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 is not available", e);
        }
    }
}
