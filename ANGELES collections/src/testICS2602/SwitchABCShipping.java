package testICS2602;
import java.util.Scanner;


public class SwitchABCShipping {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt the user for input
        System.out.print("Enter the weight of the package (in kg): ");
        double weight = scanner.nextDouble();

        System.out.print("Enter the package type (A or B): ");
        char packageType = scanner.next().toUpperCase().charAt(0); // Convert to uppercase

        System.out.print("Enter the distance to be shipped (in km): ");
        int distance = scanner.nextInt();

        // Validate input
        if (weight <= 0 || weight > 20 || (packageType != 'A' && packageType != 'B') || distance <= 0) {
            System.out.println("Invalid input. Please check the weight, package type, and distance.");
        } else {
            double rate;
            switch (packageType) {
                case 'A':
                    if (weight <= 5) {
                        rate = 10.50;
                    } else if (weight <= 10) {
                        rate = 15.75;
                    } else {
                        rate = 20.65;
                    }
                    break;
                case 'B':
                    if (weight <= 5) {
                        rate = 11.75;
                    } else if (weight <= 10) {
                        rate = 18.50;
                    } else {
                        rate = 23.65;
                    }
                    break;
                default:
                    rate = 0; // Should not happen if input is validated
                    break;
            }

            // Calculate charges
            double charge = weight * rate * (distance / 500.0);
            double evat = charge * 0.10;
            double totalCharge = charge + evat;

            // Display the results
            System.out.println("Charge: P" + charge);
            System.out.println("Total Charge (including 10% EVAT): P" + totalCharge);
        }

        scanner.close();
        
    }
}
