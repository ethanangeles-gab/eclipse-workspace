package dsa_tests;
import java.util.*;

public class Fact_Test_User {
	

	   public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        System.out.print("Enter a number to calculate the factorial: ");
	        int number = scanner.nextInt();  // User input for the number

	        System.out.println("Factorial of " + number + " is: " + factorial(number));
	    }

	    public static long factorial(int n) {
	        if (n == 0 || n == 1) {
	            return 1;
	        }
	        return n * factorial(n - 1);
	    }
	}


