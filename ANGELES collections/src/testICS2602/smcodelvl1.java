
package testICS2602;
import java.util.*;

public class smcodelvl1 {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.println("Enter effort marks: ");
            String input = scanner.nextLine().trim().toUpperCase();

            String result;

            switch (input) {
                case "O":
                    result = "Outstanding";
                    break;
                case "S":
                    result = "Satisfactory";
                    break;
                case "NI":
                    result = "Needs Improvement";
                    break;
                default:
                    result = "Invalid";
            }

            System.out.println("Effort marks: " + result);

            scanner.close();
        }
    }