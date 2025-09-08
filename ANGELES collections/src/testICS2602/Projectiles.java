package testICS2602;
import java.util.Scanner;

public class Projectiles {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        /*The x and y coordinates, as a function of time, t, of a projectile fired with an initial velocity, v,
			at an angle of theta, Ѳ, with respect to the ground, are given by these formulas:
			x = vt cos Ѳ y = vt sin Ѳ
			using this formula, write a Java program that displays a table of x and y values for a projectile
			fired with an initial velocity v (ft/sec) at an angle Ѳ. The table should contain values
			corresponding to the time interval 0 to 5 seconds in increment of 0.5 second. Use while loop.*/

        // Get user input for initial velocity (v) and launch angle (theta)
        System.out.print("Enter the initial velocity (in ft/sec): ");
        double v = scanner.nextDouble();

        System.out.print("Enter the launch angle (in degrees): ");
        double theta = Math.toRadians(scanner.nextDouble()); // Convert degrees to radians

        // Display the table header
        System.out.printf("%-10s%-10s%-10s\n", "Time (s)", "X (ft)", "Y (ft)");
        System.out.println("-------------------------");

        // Initialize time to 0 seconds
        double time = 0;

        // Use a while loop to iterate from 0 to 5 seconds in 0.5-second increments
        while (time <= 5) {
            // Calculate x and y coordinates using the projectile motion formulas
            double x = v * time * Math.cos(theta);
            double y = v * time * Math.sin(theta) - 0.5 * 32.2 * Math.pow(time, 2); // Assuming g = 32.2 ft/s^2

            // Display the current time, x, and y values
            System.out.printf("%-10.2f%-10.2f%-10.2f\n", time, x, y);

            // Increment time by 0.5 seconds for the next iteration
            time += 0.5;
        }

        scanner.close();
    }
}
