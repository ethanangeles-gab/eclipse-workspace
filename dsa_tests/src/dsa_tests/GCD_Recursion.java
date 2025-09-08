package dsa_tests;

import java.util.Scanner;

public class GCD_Recursion {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt user for input
        System.out.print("Enter the first number: ");
        int a = scanner.nextInt();
        System.out.print("Enter the second number: ");
        int b = scanner.nextInt();

        // Compute GCD using recursion
        int gcd = findGCD(a, b);

        // Output the result
        System.out.println("The GCD of " + a + " and " + b + " is: " + gcd);
    }

    // Recursive method to find GCD
    public static int findGCD(int a, int b) {
        if (b == 0) {
            return a; // Base case: when b becomes 0, gcd is a
        }
        return findGCD(b, a % b); // Recursive call with b and remainder of a divided by b
    }
}
