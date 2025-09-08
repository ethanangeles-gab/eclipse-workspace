package testICS2602;
import java.util.Scanner;

public class GradeDescription {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your letter grade (A, B, C, D, F): ");
        char grade = scanner.next().charAt(0);  // Read the first character of input
        String description;

        switch (grade) {
            case 'A':
                description = "Excellent";
                break;
            case 'B':
                description = "Good";
                break;
            case 'C':
                description = "Average";
                break;
            case 'D':
                description = "Below Average";
                break;
            case 'F':
                description = "Fail";
                break;
            default:
                description = "Invalid grade";
                break;
        }

        System.out.println("Your performance is: " + description);

        scanner.close();
    }
}
