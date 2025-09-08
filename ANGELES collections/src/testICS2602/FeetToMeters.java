package testICS2602;
public class FeetToMeters {
	public static void main(String[] args) {
		/*Write a Java program that converts feet to meters. The program should display feet from 3
		to 30 in 3-foot increments and the corresponding meter equivalents. Use while loop.*/
		       
		// Display the table header
		        System.out.printf("%-10s%-10s\n", "Feet", "Meters");
		        System.out.println("------------------");

		        // Initialize the starting feet value
		        int feet = 3;

		        // Use a while loop to iterate from 3 to 30 in 3-foot increments
		        while (feet <= 30) {
		            // Convert feet to meters
		            double meters = feetToMeters(feet);

		            // Display the current feet and its corresponding meter value
		            System.out.printf("%-10d%-10.2f\n", feet, meters);

		            // Increment feet by 3 for the next iteration
		            feet += 3;
		        }
		    }

		    // Function to convert feet to meters
		    private static double feetToMeters(int feet) {
		        // 1 foot is approximately 0.3048 meters
		        return feet * 0.3048;
		    }
	}


