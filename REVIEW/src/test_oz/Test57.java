package test_oz;
import java.util.*;

public class Test57 {

	  public static void main(String[] args) {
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

	            System.out.println("Results...\n");
	            System.out.println("\nSet 1: " + Arrays.toString(Set1));
	            System.out.println("Set 2: " + Arrays.toString(Set2));
	            System.out.println("Set 3: " + Arrays.toString(Arrays.copyOfRange(Set3, 0, ctrRay)));

	            double Raysum = 0;
	            for (int kr = 0; kr < ctrRay; kr++) {
	                Raysum += Set3[kr];
	            }
	            double meanRae = ctrRay > 0 ? Raysum / ctrRay : 0;
	            System.out.println("Average of elements in array C: " + meanRae);

	            System.out.print("Do you want to redo the operation? Type YAY. If not, press any key. Thank you!");
	            String redo = inputing.next().toUpperCase();
	            if (!redo.equals("YAY")) {
	                break;
	            }
	        }
	        inputing.close();
	    }

	    }
