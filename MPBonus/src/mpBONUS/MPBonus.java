package mpBONUS;
import java.util.*;

public class MPBonus {

	public static void main(String[] args) {
		/*Write a Java program that will load array A with N random integers (range of random values: 10 – 30). Then
			ask the user to enter an integer X between 5 and 15. Find the difference between the corresponding
			element of A[i] and X, and store the results in array B (ex. B[0]=A[0] – X; B[1]= A[1] – X; B[2]=A[2]-X, and so
			on). Then copy all elements of B that are greater or equal to X to another array, C . Compute and display
			the average of all elements of array C . Display all 3 arrays.
			The program should also meet the following requirements:
				• Validate N; N>5
				• Validate X; 5 < X < 15
				• Your program should execute for as long as the user wants to continue.*/
		
			System.out.println("Welcome aboard.");
			System.out.println("This program will let the user provide 3 sets of values. Start!");
	        Scanner inputing = new Scanner(System.in);
	        for (;;) {
	            int NAT;
	            do {
	                System.out.print("Provide a value which is above 5: ");
	                NAT = inputing.nextInt();

	                if (NAT <= 5) {
	                    System.out.println("INVALID! Reenter input, should be above 5.");
	                }
	            } while (NAT <= 5);
	            int[] Set1 = new int[NAT];
	            Random choosing = new Random();
	            for (int kr = 0; kr < NAT; kr++) {
	                Set1[kr] = choosing.nextInt(21) + 10;
	            }

	            int XCE;
	            do {
	                System.out.print("Provide any value from 5 to 15: ");
	                XCE = inputing.nextInt();

	                if (XCE < 5 || XCE > 15) {
	                    System.out.println("INVALID! Reenter input, should be from 5 to 15.");
	                }
	            } while (XCE < 5 || XCE > 15);

	            int[] Set2 = new int[NAT];
	            for (int kr = 0; kr < NAT; kr++) {
	                Set2[kr] = Set1[kr] - XCE;
	            }

	            int[] Set3 = new int[NAT];
	            int ctrRay = 0;
	            for (int kr = 0; kr < NAT; kr++) {
	                if (Set2[kr] >= XCE) {
	                    Set3[ctrRay++] = Set2[kr];
	                }
	            }

	            System.out.println("\nResults...");
	            System.out.println("Set 1: " + Arrays.toString(Set1));
	            System.out.println("Set 2: " + Arrays.toString(Set2));
	            System.out.println("Set 3: " + Arrays.toString(Arrays.copyOfRange(Set3, 0, ctrRay)));

	            double Raysum = 0;
	            for (int kr = 0; kr < ctrRay; kr++) {
	                Raysum += Set3[kr];
	            }
	            double meanRae = ctrRay > 0 ? Raysum / ctrRay : 0;
	            System.out.println("Average of elements in array C: " + meanRae);

	            System.out.print("\nThank you!Do you want to redo the operation? Type YAY. If not, press any key.");
	            String redo = inputing.next().toUpperCase();
	            if (!redo.equals("YAY")) {
	                break;
	            }
	        }
	        inputing.close();
	}

}
