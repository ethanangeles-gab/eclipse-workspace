package dsa_iterative;
import java.util.Scanner;

public class Fact_Test {
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        System.out.print("Enter a number to calculate the factorial: ");
	        int number = scanner.nextInt();  // User input for the number

	        if (number < 0) {
	            System.out.println("Factorial is not defined for negative numbers.");
	        } else {
	            System.out.println("Factorial of " + number + " is: " + factorial(number));
	        }
	    }

	    public static long factorial(int n) {
	        if (n < 0) {
	            throw new IllegalArgumentException("Number must be non-negative");
	        }

	        long result = 1;
	        for (int i = 1; i <= n; i++) {
	            result *= i;
	        }
	        return result;
	    }
	}

