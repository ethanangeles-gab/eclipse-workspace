package arrayFormativeLab2602;
import java.util.*;
public class SmallestLargest {
	    public static void main(String[] args) 
	    {
	        Scanner in = new Scanner(System.in);
	        Random rand = new Random();
	        int max,min,i;
	        System.out.print("How many random numbers to generate? ");
	        int[] num = new int[10];
	        //load the array num
	        for(i=0; i<10; i++)
	            num[i]=1+rand.nextInt(100);
	        //display num
	        System.out.println("Array num: "+Arrays.toString(num));  
	        //find max and min
	        max=num[0];
	        min=num[0];
	        for(i=1; i<10; i++)
	        {
	            if(max<num[i])
	              max=num[i];
	            if(min>num[i])
	                min=num[i];
	        }
	        System.out.println("max is "+max);
	        System.out.println("min is "+min);
	        System.out.println();
	    }
	}

