package arrayFormativeLab2602;
import java.util.*;

public class TESTicles {

	public static void main(String[] args) {
		        Scanner scanner = new Scanner(System.in);

		        // Assuming N is even
		        System.out.print("Enter the value of N (even): ");
		        int N = scanner.nextInt();

		        if (N % 2 != 0) {
		            System.out.println("N should be even. Exiting program.");
		            return;
		        }

		        // Create arrays
		        int[] arr1 = new int[N];
		        int[] arr2 = new int[N];

		        // Input elements for arr1
		        System.out.println("Enter elements for Arr1:");
		        for (int i = 0; i < N; i++) {
		            System.out.print("Element " + (i + 1) + ": ");
		            arr1[i] = scanner.nextInt();
		        }

		        // Input elements for arr2
		        System.out.println("Enter elements for Arr2:");
		        for (int i = 0; i < N; i++) {
		            System.out.print("Element " + (i + 1) + ": ");
		            arr2[i] = scanner.nextInt();
		        }

		        // Interchange elements between arr1 and arr2
		        for (int i = 0; i < N; i++) {
		            int temp = arr1[i];
		            arr1[i] = arr2[i];
		            arr2[i] = temp;
		        }

		        // Display original and new elements for both arrays
		        System.out.println("\nOriginal elements for Arr1:");
		        displayArray(arr1);

		        System.out.println("\nOriginal elements for Arr2:");
		        displayArray(arr2);

		        System.out.println("\nNew elements for Arr1 after interchange:");
		        displayArray(arr1);

		        System.out.println("\nNew elements for Arr2 after interchange:");
		        displayArray(arr2);

		        // Close the scanner
		        scanner.close();
		    }

		    // Helper method to display elements of an array
		    private static void displayArray(int[] array) {
		        for (int i = 0; i < array.length; i++) {
		            System.out.print(array[i] + " ");
		        }
		        System.out.println();
		    }


	}
