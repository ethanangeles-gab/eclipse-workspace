package testICS2602;
import java.util.Scanner;

/*Write a program that prompts the user to enter the radius of the circular
waxed paper. The program should then output the length of the removed
sector so that the resulting cup is of maximum volume. Calculate your
answer to two decimal places.*/

public class Volume {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the radius of the circular waxed paper: ");
        double radius = scanner.nextDouble();

        double theta = findOptimalAngle(radius);
        double sectorLength = radius * theta;

        System.out.printf("To maximize the volume, remove a sector of length: %.2f\n", sectorLength);

        scanner.close();
    }

    private static double findOptimalAngle(double radius) {
        double epsilon = 1e-6; // Small value for precision
        double maxTheta = 2 * Math.PI; // Maximum possible angle

        double left = 0;
        double right = maxTheta;

        // Use binary search to find the optimal angle
        while (right - left > epsilon) {
            double mid = (left + right) / 2;
            double volume = calculateVolume(radius, mid);

            if (calculateVolume(radius, mid - epsilon) > volume) {
                right = mid;
            } else {
                left = mid;
            }
        }

        return (left + right) / 2;
    }

    private static double calculateVolume(double radius, double theta) {
        double height = radius - radius * Math.cos(theta / 2);
        return (1.0 / 3) * Math.PI * Math.pow(radius, 2) * height;
    }
}
