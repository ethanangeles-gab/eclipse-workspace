package Quiz;
import java.util.Scanner;

public class UserInputProgram {
    public static void main(String[] args) {
        // Assume x has a predefined value
        double x = 10.0;

        // Create a Scanner object to read user input
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter the value of y
        System.out.print("Enter the value of y: ");

        // Read the user input for y
        double y = scanner.nextDouble();

        // Perform the operation x = x + 3/y
        x = x + 3 / y;

        // Display the result
        System.out.println("The result of x + 3/y is: " + x);

        // Close the Scanner
        scanner.close();
    }
}
