package test_oz;
import java.util.*;

public class Test_Oz {

	    private int[] A;
	    private int[] B;
	    private int[] C;

	    public Test_Oz() {
	        // Initialize arrays
	        Scanner scanner = new Scanner(System.in);

	        // Validate N; N > 5
	        int N;
	        do {
	            System.out.print("Enter the value of N (greater than 5): ");
	            N = scanner.nextInt();
	        } while (N <= 5);

	        A = new int[N];
	        B = new int[N];
	        C = new int[N];

	        // Load array A with random integers (range: 10 - 30)
	        Random random = new Random();
	        for (int i = 0; i < N; i++) {
	            A[i] = random.nextInt(21) + 10; // Generate random integers in the range [10, 30]
	        }

	        // Ask the user to enter an integer X between 5 and 15
	        int X;
	        do {
	            System.out.print("Enter an integer X between 5 and 15: ");
	            X = scanner.nextInt();
	        } while (X < 5 || X > 15);

	        // Find the difference between A[i] and X, and store the results in array B
	        for (int i = 0; i < N; i++) {
	            B[i] = A[i] - X;
	        }

	        // Copy elements of B that are greater or equal to X to array C
	        int countC = 0;
	        for (int i = 0; i < N; i++) {
	            if (B[i] >= X) {
	                C[countC++] = B[i];
	            }
	        }

	        // Display all arrays
	        System.out.println("\nArray A: " + Arrays.toString(A));
	        System.out.println("Array B: " + Arrays.toString(B));
	        System.out.println("Array C: " + Arrays.toString(Arrays.copyOfRange(C, 0, countC)));

	        // Compute and display the average of all elements of array C
	        double averageC = calculateAverage(Arrays.copyOfRange(C, 0, countC));
	        System.out.println("Average of elements in array C: " + averageC);

	        // Close the scanner
	        scanner.close();
	    }

	    private double calculateAverage(int[] array) {
	        if (array.length == 0) {
	            return 0;
	        }

	        int sum = 0;
	        for (int value : array) {
	            sum += value;
	        }

	        return (double) sum / array.length;
	    }

	    public static void main(String[] args) {
	        // Create an instance of ArrayOperations to execute the program
	        new Test_Oz();
	    }

	    }
	
	
