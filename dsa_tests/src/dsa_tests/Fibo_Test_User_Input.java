
package dsa_tests;
import java.util.*;

public class Fibo_Test_User_Input {

	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        System.out.print("Enter the number of terms for the Fibonacci sequence: ");
	        int n = scanner.nextInt();  // User input for the number of terms

	        System.out.println("Fibonacci sequence up to " + n + " terms:");
	        for (int i = 0; i < n; i++) {
	            System.out.print(fibonacci(i) + " ");
	        }
	    }

	    public static int fibonacci(int n) {
	        if (n == 0) return 0;
	        if (n == 1) return 1;
	        return fibonacci(n - 1) + fibonacci(n - 2);
	    }


	}

