import java.util.*;

public class InterchangeElementsOfTwoArray {

	public static void main (String[] args)
	{
		// instantiate a Scanner object
		final Scanner IN = new Scanner (System.in);
		
		// initialize variables
		int size, ctr, Arr1[], Arr2[], placeholder = 0;
		
		// gather user input
		System.out.print("Enter the array size: ");
		size = IN.nextInt();
		
		// initialize array
		Arr1 = new int[size];
		Arr2 = new int[size];
		
		// collect data
		for (ctr = 0; ctr < size; ctr++)
		{
			System.out.print("Enter numbers for the first array: ");
			Arr1[ctr] = IN.nextInt();
		}
		
		System.out.println();
		
		for (ctr = 0; ctr < size; ctr++)
		{
			System.out.print("Enter numbers for the second array: ");
			Arr2[ctr] = IN.nextInt();
		}
		
		
		// display original elements
		System.out.print("\nFirst Array            : ");
		
		for (int first : Arr1)
			System.out.print(first + " ");
		
		System.out.print("\nSecond Array           : ");
		
		for (int second : Arr2)
			System.out.print(second + " ");
		
		
		// interchange
		for (ctr = 0; ctr < size; ctr++)
		{
			placeholder = Arr1[ctr];
			Arr1[ctr] = Arr2[ctr];
			Arr2[ctr] = placeholder;
		}
		
		// Display interchanged elements
		System.out.print("\nSwapped first array    : ");
		
		for (int reversed : Arr1)
			System.out.print(reversed + " ");
		
		System.out.print("\nSwapped second array   : ");
		
		for (int reversed : Arr2)
			System.out.print(reversed + " ");
		
		IN.close();
	}
}