package test_oz;
import java.util.*;

public class Test56 {

	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Loop to execute the program as long as the user wants to continue
        while (true) {
            // Validate N; N > 5
            int N;
            do {
                System.out.print("Enter the value of N (greater than 5): ");
                N = scanner.nextInt();
            } while (N <= 5);

            // Create array A and load it with random integers (range: 10 - 30)
            int[] A = new int[N];
            Random random = new Random();
            for (int i = 0; i < N; i++) {
                A[i] = random.nextInt(21) + 10; // Generate random integers in the range [10, 30]
            }

            // Display array A
            System.out.println("\nArray A: " + Arrays.toString(A));

            // Validate X; 5 < X < 15
            int X;
            do {
                System.out.print("Enter an integer X between 5 and 15: ");
                X = scanner.nextInt();
            } while (X <= 5 || X >= 15);

            // Create array B and find the difference between A[i] and X
            int[] B = new int[N];
            for (int i = 0; i < N; i++) {
                B[i] = A[i] - X;
            }

            // Display array B
            System.out.println("Array B: " + Arrays.toString(B));

            // Create array C and copy elements of B that are greater or equal to X
            int countC = 0;
            for (int i = 0; i < N; i++) {
                if (B[i] >= X) {
                    countC++;
                }
            }

            int[] C = new int[countC];
            int indexC = 0;
            for (int i = 0; i < N; i++) {
                if (B[i] >= X) {
                    C[indexC++] = B[i];
                }
            }

            // Display array C
            System.out.println("Array C: " + Arrays.toString(C));

            // Compute and display the average of all elements of array C
            if (countC > 0) {
                int sumC = 0;
                for (int element : C) {
                    sumC += element;
                }

                double averageC = (double) sumC / countC;
                System.out.println("Average of elements in array C: " + averageC);
            } else {
                System.out.println("No elements in array C to compute the average.");
            }

            // Ask the user if they want to continue
            System.out.print("Do you want to continue? (yes/no): ");
            String choice = scanner.next().toLowerCase();

            if (!choice.equals("yes")) {
                break;
            }
        }

        // Close the scanner
        scanner.close();
    }
}