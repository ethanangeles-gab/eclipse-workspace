package testICS2602;
import java.util.*;
public class Array1dRandomSearch 
{
    public static void main(String[] args) 
    {
       Scanner in = new Scanner(System.in);
       int i, size, max, min;
       System.out.print("How many random numbers to generate? ");
       size=in.nextInt();
       int[] num = new int[size];
       double[] dnum = new double[size];
       Random rand = new Random();   // create instance of Random class
        // Generate random integers in range 50 to 100
       for(i=0; i<size; i++)
              num[i] = 50+rand.nextInt(51);    //20 is the scaling factor(produces nos. 0-19)
       System.out.println("Array num : "+Arrays.toString(num));
//generate random floating-pt values
       for(i=0; i <size; i++)
              dnum[i] = rand.nextDouble();
       System.out.println("Floating-pt random numbers: ");
       //System.out.println("Array num : "+Arrays.toString(dnum));  
       for(i=0; i <size; i++)
            System.out.printf("%5.2f",dnum[i]); 
       System.out.println();
    }
    
}