package test_oz;
import java.util.*;

public class Test55 {
	  public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        do {
	            // Validate N; N > 5
	            int N;
	            do {
	                System.out.print("Enter the value of N (greater than 5): ");
	                N = scanner.nextInt();
	            } while (N <= 5);

	            // Create array A with random integers (range: 10 - 30)
	            int[] A = new int[N];
	            Random random = new Random();
	            for (int i = 0; i < N; i++) {
	                A[i] = random.nextInt(21) + 10; // Generate random integers in the range [10, 30]
	            }

	            // Validate X; 5 < X < 15
	            int X;
	            do {
	                System.out.print("Enter an integer X between 5 and 15: ");
	                X = scanner.nextInt();
	            } while (X <= 5 || X >= 15);

	            // Calculate differences and store in array B
	            int[] B = new int[N];
	            for (int i = 0; i < N; i++) {
	                B[i] = A[i] - X;
	            }

	            // Copy elements of B that are greater or equal to X to array C
	            int countC = 0;
	            int[] C = new int[N];
	            for (int i = 0; i < N; i++) {
	                if (B[i] >= X) {
	                    C[countC++] = B[i];
	                }
	            }

	            // Display all arrays
	            System.out.println("\nArray A: " + Arrays.toString(A));
	            System.out.println("Array B: " + Arrays.toString(B));
	            System.out.println("Array C: " + Arrays.toString(Arrays.copyOfRange(C, 0, countC)));

	            // Compute and display the average of all elements of array C without using a separate method
	            double sumC = 0;
	            for (int i = 0; i < countC; i++) {
	                sumC += C[i];
	            }
	            double averageC = countC > 0 ? sumC / countC : 0;
	            System.out.println("Average of elements in array C: " + averageC);

	            // Ask the user if they want to continue
	            System.out.print("Do you want to continue? (Enter 'yes' to continue): ");
	        } while (scanner.next().equalsIgnoreCase("yes"));

	        // Close the scanner
	        scanner.close();
	

	}

}
