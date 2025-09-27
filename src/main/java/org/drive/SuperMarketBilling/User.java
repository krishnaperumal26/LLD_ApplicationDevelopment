package org.drive.SuperMarketBilling;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.regex.Pattern;

public class User {
    private String username;
    private String password;
    private String role; // "buyer" or "seller"
    private boolean isLoggedIn;

    public User(String username, String password, String role) {
        this.username = username;
        this.password = encryptPassword(password);
        this.role = role;
        this.isLoggedIn = false;
    }

    public String getUsername() {
        return username;
    }

    public String getRole() {
        return role;
    }

    public boolean isLoggedIn() {
        return isLoggedIn;
    }

    public void setLoggedIn(boolean loggedIn) {
        isLoggedIn = loggedIn;
    }

    // Method to encrypt password using SHA-256 algorithm
    private String encryptPassword(String password) {
        // Start try block to handle potential encryption errors
        try {
            // Create MessageDigest instance for SHA-256 encryption
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            // Convert password to bytes and generate hash
            byte[] hash = md.digest(password.getBytes());
            // Create StringBuilder to store the final hexadecimal string
            StringBuilder hexString = new StringBuilder();
            // Loop through each byte in the hash
            for (byte b : hash) {
                // Convert byte to hexadecimal string, mask with 0xff to handle negative bytes
                String hex = Integer.toHexString(0xff & b);
                // If hex is single digit, append a leading zero
                if (hex.length() == 1) hexString.append('0');
                // Append the hex value to the final string
                hexString.append(hex);
            }
            // Return the complete encrypted password as a string
            return hexString.toString();
        // Catch block for handling algorithm-related exceptions
        } catch (NoSuchAlgorithmException e) {
            // Print the stack trace for debugging
            e.printStackTrace();
            // Return null to indicate encryption failure
            return null;
        }
    }

    public boolean validatePassword(String inputPassword) {
        String encryptedInput = encryptPassword(inputPassword);
        return encryptedInput != null && encryptedInput.equals(this.password);
    }

    public static boolean isValidPassword(String password) {
        // Password must be at least 8 characters long and contain at least one number, 
        // one uppercase letter, one lowercase letter, and one special character
        String passwordRegex = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,}$";
        return Pattern.matches(passwordRegex, password);
    }
} 