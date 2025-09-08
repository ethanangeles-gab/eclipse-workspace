package dsa_iterative;

import java.util.Scanner;

public class GCD_Iterative {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Prompt user for input
        System.out.print("Enter the first number: ");
        int a = scanner.nextInt();
        System.out.print("Enter the second number: ");
        int b = scanner.nextInt();
        // Compute GCD using iteration
        int gcd = findGCD(a, b);
        // Output the result
        System.out.println("The GCD of " + a + " and " + b + " is: " + gcd);
    }

    // Iterative method to find GCD
    public static int findGCD(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a; // When b becomes 0, a contains the GCD
    }
}

