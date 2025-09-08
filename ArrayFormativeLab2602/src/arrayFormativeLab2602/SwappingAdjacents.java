package arrayFormativeLab2602;

import java.util.Scanner;

public class SwappingAdjacents {

	 public static void main(String[] args) {
	    	// Inputs
	        Scanner yo = new Scanner(System.in);
	        System.out.println ("This program will provide a set of numbers using an even array size.");
	        System.out.print("Provide an even array size: ");
	        int x = yo.nextInt();

	        // if odd number...
	        if (x % 2 != 0) {
	            System.out.println("Sorry, you need to provide an even number. Exiting...");
	            System.exit(0);
	        }
	        
	        // Array input
	        int[] ha = new int[x];
	        System.out.println("Provide a number: ");
	        for (int a = 0; a < x; a++) {
	            System.out.print("Number: ");
	            ha[a] = yo.nextInt();
	        }
	        
	        // Display results
	        System.out.println ("\nFinal results... ");
	        System.out.println("Result: ");
	        for (int ar : ha) {
	            System.out.print(ar + " ");
	        }
	        
	        // Condition to swap
	        for (int a = 0, diff = 0; a < x - 1; a += 2) {
	        	diff = ha[a];
	            ha[a] = ha[a + 1];
	            ha[a + 1] = diff;
	        }
	        
	        // Display swapped results
	        System.out.println("\nWhen swapped: ");
	        for (int ar : ha) {
	            System.out.print(ar + " ");
	        }
	        System.out.println("\n\nThank you!");
	        System.exit(0);
	    }

	}
