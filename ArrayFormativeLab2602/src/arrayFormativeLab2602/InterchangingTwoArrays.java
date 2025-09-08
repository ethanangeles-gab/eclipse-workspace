package arrayFormativeLab2602;
import java.util.Scanner;

public class InterchangingTwoArrays {

	public static void main(String[] args) {
		// Input values
		System.out.println("This program will interchange the following two arrays containing two sets of values.");
		Scanner yo = new Scanner(System.in);
        int i, x, temp;
        System.out.print("Provide array size number: ");
        x = yo.nextInt();
        int[] Arr1 = new int[x];
        int[] Arr2 = new int[x];
        System.out.println("Provide First set of values:");
        for (i = 0; i < x; i++) {
            System.out.print("Value: ");
            Arr1[i] = yo.nextInt();
        }
        
        // Conditions
        System.out.println("Provide Second set of values:");
        for (i = 0; i < x; i++) {
            System.out.print("Value: ");
            Arr2[i] = yo.nextInt();
        }
        for (i = 0; i < x; i++) {
            temp = Arr1[i];
            Arr1[i] = Arr2[i];
            Arr2[i] = temp;
        }
        
        // Final values
        System.out.println("Swapping values...");
        System.out.print("\n Final First Array value(s)  : ");
		
		for (int y : Arr1)
			System.out.print(y + " ");
		
		System.out.print("\n Final Second Array value(s)   : ");
		for (int y : Arr2)
			System.out.print(y + " ");
		System.out.println("\nSwapping complete. Thank you!");
		System.exit(0);
    }	
	}


