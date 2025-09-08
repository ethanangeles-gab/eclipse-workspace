package dsa_iterative;

import java.util.Scanner;

public class Fibo_Test{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of terms for the Fibonacci sequence: ");
        int n = scanner.nextInt();  // User input for the number of terms

        if (n <= 0) {
            System.out.println("Number of terms must be positive.");
        } else {
            System.out.println("Fibonacci sequence up to " + n + " terms:");
            printFibonacciSequence(n);
        }
    }

    public static void printFibonacciSequence(int n) {
        int a = 0, b = 1;

        // Print the first term if n > 0
        if (n > 0) {
            System.out.print(a + " ");
        }

        // Print the second term if n > 1
        if (n > 1) {
            System.out.print(b + " ");
        }

        // Calculate and print the remaining terms
        for (int i = 2; i < n; i++) {
            int next = a + b;
            System.out.print(next + " ");
            a = b;
            b = next;
        }
    }
}

