package dsa_iterative;

import java.util.Scanner;

public class PasscodeValidator {
    private static final String CORRECT_PASSCODE = "1234"; // Example passcode

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String userPasscode;
        boolean isPasscodeAccepted = false;

        while (!isPasscodeAccepted) {
            System.out.println("Please enter the passcode:");
            userPasscode = scanner.nextLine();

            if (userPasscode.equals(CORRECT_PASSCODE)) {
                System.out.println("Passcode accepted.");
                isPasscodeAccepted = true; // Exit loop if passcode is correct
            } else {
                System.out.println("Incorrect passcode. Please try again.");
            }
        }
    }
}
