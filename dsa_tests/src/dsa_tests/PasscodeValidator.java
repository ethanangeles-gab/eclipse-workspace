package dsa_tests;

import java.util.Scanner;

public class PasscodeValidator {
    private static final String CORRECT_PASSCODE = "1234"; // Example passcode

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter the passcode:");
        String userPasscode = scanner.nextLine();

        // Validate passcode using recursion
        validatePasscode(userPasscode);
    }

    public static void validatePasscode(String userPasscode) {
        if (userPasscode.equals(CORRECT_PASSCODE)) {
            System.out.println("Passcode accepted.");
        } else {
            System.out.println("Incorrect passcode. Please try again:");
            Scanner scanner = new Scanner(System.in);
            String newPasscode = scanner.nextLine();
            // Recursive call to validate passcode
            validatePasscode(newPasscode);
        }
    }
}




