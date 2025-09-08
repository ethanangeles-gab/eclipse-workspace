package arrayFormativeLab2602;

import java.util.*;

public class TestEvenSM {

	public static void main (String[] args)
	{
		Scanner in = new Scanner(System.in);
        int[] array = new int[10];
        System.out.println("Input an even number:");
        	
        for (int i = 0; i < 10; i++) {
            array[i] = in.nextInt();
            { if (i%2==0)
            	System.out.println ("Invalid! ODD NUMBER DETECTED! ENDING PROGRAM... ");
            }
        }
        int min = array[0];
        int max = array[0];
        for (int i = 1; i < 10; i++) {
            if (max<array[i]) {
                max=array[i];
            } if (min>array[i]) {
                min=array[i];
            }
        }
        System.out.println("Minimum value: " + min);
        System.out.println("Maximum value: " + max);
		
	}
}