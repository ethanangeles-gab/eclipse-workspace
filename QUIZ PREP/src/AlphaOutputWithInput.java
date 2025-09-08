import java.util.Scanner;

public class AlphaOutputWithInput {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner scanner = new Scanner(System.in);

        // Declare and initialize the array alpha
        int[] alpha = new int[15];

        // Prompt the user to enter values for the array
        System.out.println("Enter 15 integer values for the array:");

        // Populate the array with user input
        for (int i = 0; i < alpha.length; i++) {
            System.out.print("Value for element " + i + ": ");
            alpha[i] = scanner.nextInt();
        }

        // Close the Scanner to prevent resource leak
        scanner.close();

        // Output the array with five elements per line
        for (int i = 0; i < alpha.length; i++) {
            System.out.print(alpha[i] + " ");

            // Move to the next line after every five elements
            if ((i + 1) % 5 == 0) {
                System.out.println();
            }
        }
    }
}
