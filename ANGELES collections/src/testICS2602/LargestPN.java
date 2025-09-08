package testICS2602;
import java.util.Scanner;

/*Write a Java program that ask the user to enter a series of positive integers (use 0 to stop the series). After
	all the numbers have been entered, the program should display the the largest prime number in the series.
	Input validation : numbers should be greater than 0.*/

public class LargestPN {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a series of positive integers (enter 0 to stop):");

        int largestPrime = 0;

        while (true) {
            System.out.print("Enter a positive integer (or 0 to stop): ");
            int number = scanner.nextInt();

            if (number == 0) {
                break; // Stop the loop if 0 is entered
            } else if (number > 0) {
                if (isPrime(number) && number > largestPrime) {
                    largestPrime = number;
                }
            } else {
                System.out.println("Please enter a positive integer greater than 0.");
            }
        }

        if (largestPrime > 0) {
            System.out.println("The largest prime number in the series is: " + largestPrime);
        } else {
            System.out.println("No prime numbers were entered.");
        }

        scanner.close();
    }

    // Function to check if a number is prime
    private static boolean isPrime(int num) {
        if (num <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }
}
