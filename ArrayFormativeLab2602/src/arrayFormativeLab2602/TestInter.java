package arrayFormativeLab2602;
import java.util.*;

public class TestInter {

	public static void main(String[] args) {
		        Scanner scanner = new Scanner(System.in);
		        int i, x, temp;
		        System.out.print("Input array size: ");
		        x = scanner.nextInt();
		        int[] arr1 = new int[x];
		        int[] arr2 = new int[x];
		        System.out.println("Input for Array 1:");
		        for (i = 0; i < x; i++) {
		            System.out.print("Value: ");
		            arr1[i] = scanner.nextInt();
		        }
		        System.out.println("Input for Array 2:");
		        for (i = 0; i < x; i++) {
		            System.out.print("Value: ");
		            arr2[i] = scanner.nextInt();
		        }
		        for (i = 0; i < x; i++) {
		            temp = arr1[i];
		            arr1[i] = arr2[i];
		            arr2[i] = temp;
		        }
		        System.out.print("\nNew first array    : ");
				
				for (int y : arr1)
					System.out.print(y + " ");
				
				System.out.print("\nNew second array   : ");
				
				for (int y : arr2)
					System.out.print(y + " ");
		    }
}