package arrayFormativeLab2602;
import java.util.Scanner;

public class SmallestAndLargestValues {
    public static void main(String[] args) {
    	// Input 10 values...
        Scanner yo = new Scanner(System.in);
        System.out.println("This program will allow the user to give 10 values. Begin now.");
        int[] res = new int[10];
        System.out.println("Provide 10 numbers:");
        for (int num = 0; num < 10; num++) {
            res[num] = yo.nextInt();
        }
        
        // Provide conditions...
        int lar = res[0]; int sma = res[0];
        for (int num = 1; num < 10; num++) {
            if (lar<res[num])
            { lar=res[num];
            } 
            else if (sma>res[num])
            { sma=res[num];
            }
        }
        
        // Display smallest and largest values...
        System.out.println("The following are the smallest and largest values...");
        System.out.println("Smallest: " + sma);
        System.out.println("Largest: " + lar);
        System.out.println("THANK YOU!");
        System.exit(0);
    }
}
//ANGELES

