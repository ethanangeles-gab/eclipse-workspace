package arrayFormativeLab2602;
import java.util.*;

public class TestSM {
	    public static void main(String[] args) {
	        Scanner in = new Scanner(System.in);
	        int[] array = new int[10];
	        System.out.println("Input a number:");
	        for (int i = 0; i < 10; i++) {
	            array[i] = in.nextInt();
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
//SmallestLargest
