package testICS2602;

import java.util.Scanner;

public class TestSmall {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Define the size of the array
        int size = 10;

        // Initialize the array
        int[] array = new int[size];

        // Read elements from the user
        System.out.println("Enter 10 elements:");

        for (int i = 0; i < size; i++) {
            System.out.print("Enter element: ");
            array[i] = scanner.nextInt();
        }

        // Find the smallest and largest elements
        int min = array[0];
        int max = array[0];

        for (int i = 1; i < size; i++) {
            if (array[i] < min) {
                min = array[i];
            }
            if (array[i] > max) {
                max = array[i];
            }
        }

        // Display the results
        System.out.println("Smallest element: " + min);
        System.out.println("Largest element: " + max);

        // Close the scanner
        scanner.close();
    }
}
