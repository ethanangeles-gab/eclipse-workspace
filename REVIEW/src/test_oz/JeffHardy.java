package test_oz;
import java.util.*;

public class JeffHardy {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random randomno = new Random();
        int number, integer, repeat, sum = 0, i = 0;

        do {
            do {
                System.out.print("Input the size of the array (N > 5): ");
                number = scanner.nextInt();
                while (number <= 5) 
                
                {
                    System.out.print("ERROR: Must be greater than 5: ");
                    number = scanner.nextInt();
                }

            } while (number <= 5);

            do {
                System.out.print("Input an integer between 5 and 15: ");
                integer = scanner.nextInt();
                while (integer <= 5 || integer >= 15) {
                    System.out.print("ERROR: Must be between 5 and 15: ");
                    integer = scanner.nextInt();
                }
            } while (integer <= 5 || integer >= 15);

            int[] UNO = new int[number];
            int[] DOS = new int[number];
            int[] TRES = new int[number];
            int ctr = 0;
            for (i = 0; i < number; i++)
                UNO[i] = randomno.nextInt(21) + 10;

            for (i = 0; i < number; i++)
                DOS[i] = UNO[i] - integer;

            for (i = 0; i < number; i++) {
                if (DOS[i] >= integer) {
                    TRES[ctr++] = DOS[i];
                }
            }

            System.out.println("Array A: " + Arrays.toString(UNO));
            System.out.println("Array B: " + Arrays.toString(DOS));
            System.out.print("Array C: [");
            for (i = 0; i < ctr; i++) {
                System.out.print(TRES[i]);
                if (i < ctr - 1) {
                    System.out.print(", ");
                }
                
            }
            System.out.println("]");
            if (ctr > 0) {
                for (i = 0; i < ctr; i++) {
                    sum += TRES[i];
                }
                double averageC = (double) sum / ctr;
                System.out.println("Average of elements in array C: " + averageC);
            } else {
                System.out.println("NO ELEMENTS DETECTED FOR ARRAY C");
            }
            System.out.print("To continue, type 1: ");
            repeat = scanner.nextInt();
            System.out.println();

        } while (repeat == 1);
        System.out.println("The program has ended.");
        scanner.close();
    }
}

// SAMPLE