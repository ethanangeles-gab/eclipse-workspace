package arrayFormativeLab2602;
import java.util.*;

public class Potwenty {

			public static void main (String[] args)
			{
				// instantiate a Scanner object
				final Scanner IN = new Scanner (System.in);
				
				// initialize variables
				int size, ctr, placeholder, array[];
				
				// gather user input
				System.out.print("Enter even array size: ");
				
				// check if array size is even number
				for (size = IN.nextInt(); size % 2 != 0; size = IN.nextInt())
					System.out.print("Invalid! Enter even array size: ");
			
				
				// initialize array
				array = new int[size];
				
				// collect data
				for (ctr = 0; ctr < size; ctr++)
				{
					System.out.print("Enter numbers: ");
					array[ctr] = IN.nextInt();
				}
				
				System.out.print("\nOriginal Array: ");
				
				for (int elements : array)
					System.out.print(elements + " ");
				

				// Swap numbers
				for (ctr = 1; ctr < size; ctr++)
				{
					if (ctr % 2 != 0)
					{
						placeholder = array[ctr-1];
						array[ctr-1] = array[ctr];
						array[ctr] = placeholder;
					}
				}
				
				// Display swapped output
				System.out.print("\nSwapped Array: ");
				
				for (int elements : array)
					System.out.print(elements + " ");
				
			}


		}
