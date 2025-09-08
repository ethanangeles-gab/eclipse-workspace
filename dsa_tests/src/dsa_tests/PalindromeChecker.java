package dsa_tests;

import java.util.Scanner;

public class PalindromeChecker {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string to check for palindrome: ");
        String input = scanner.nextLine();
        scanner.close();

        // Remove non-alphanumeric characters and convert to lowercase for uniform comparison
        String cleanedInput = input.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        if (isPalindrome(cleanedInput)) {
            System.out.println("\"" + input + "\" is a palindrome.");
        } else {
            System.out.println("\"" + input + "\" is not a palindrome.");
        }
    }

    // Recursive method to check if a string is a palindrome
    public static boolean isPalindrome(String str) {
        // Base cases
        if (str.length() <= 1) {
            return true; // Single character or empty string is a palindrome
        }

        // Check if the first and last characters are the same
        if (str.charAt(0) != str.charAt(str.length() - 1)) {
            return false; // Not a palindrome if characters do not match
        }

        // Recursive call on the substring excluding the first and last characters
        return isPalindrome(str.substring(1, str.length() - 1));
    }
}
