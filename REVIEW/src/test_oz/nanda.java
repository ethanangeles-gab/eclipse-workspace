package test_oz;
import java.util.*;


public class nanda {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int number, integer, repeat, sumC = 0, countC = 0, i = 0; 
        
        do {
            do {
                System.out.print("Input the size of the array (N > 5): ");
                number = scanner.nextInt();
                while (number <= 5)
				{
					System.out.print("ERROR: Must be greater than 5: ");
					number = scanner.nextInt();
				}
				
            } 
            
            while (number <= 5);
                           
      
            do {
                System.out.print("Input an integer X between 5 and 15: ");
                integer = scanner.nextInt();
                while (integer <= 5 || integer >= 15)
				{
					System.out.print("ERROR: Must be between 5 and 15: ");
					integer = scanner.nextInt();
				}
            } while (integer <= 5 || integer >= 15);
            
            int[] UNO = new int[number];
            int[] DOS = new int[number];
            int[] TRES = new int[number];
            
            for (i = 0; i < number; i++) 
            	UNO[i] = random.nextInt(21) + 10; // Range: 10 - 30
            

          
            for (i = 0; i < number; i++) 
            	DOS[i] = UNO[i] - integer;
            

           
            for (i = 0; i < number; i++) 
                if (DOS[i] >= integer) {
                	TRES[countC++] = DOS[i];
                
            }

            if (countC > 0) {
                for (i = 0; i < countC; i++) {
                    sumC += TRES[i];
                }
                double averageC = (double) sumC / countC;
                System.out.println("Average of elements in array C: " + averageC);
            } else {
                System.out.println("NO ELEMENTS DETECTED FOR ARRAY C");
            }

            System.out.println("Array A: " + Arrays.toString(UNO));
            System.out.println("Array B: " + Arrays.toString(DOS));
            System.out.println("Array C: " + Arrays.toString(Arrays.copyOfRange(TRES, 0, countC)));

            System.out.print("to continue, type 1: ");
            repeat = scanner.nextInt();
			System.out.println();
			
	} while (repeat == 1);

        scanner.close();
    }
}