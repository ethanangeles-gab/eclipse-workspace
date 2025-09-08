package test_oz;
import java.util.*;

public class po21 {

	public static void main(String[] args) {
		{
			final Scanner hi = new Scanner (System.in);
			final Random hello = new Random();
			
			
			int welcome = 0;
			
			
			do {
				int Ses1[], Ses2[], Ses3[], a, idx, dynamicNo, arraySize, dySize=0, dyIdx;
				double sum = 0;
				
				System.out.print("Input number of values: ");
				arraySize=hi.nextInt();
				
				while (arraySize<=5)
				{
					System.out.print("ERROR: Invalid input! Try again: ");
					arraySize=hi.nextInt();
				}
				
				Ses1=new int [arraySize];
				Ses2= new int [arraySize];
				
				System.out.print("Input values of a: ");
				a = hi.nextInt();
				
				while (a<=5||a>=15)
				{
					System.out.print("ERROR: Must be between 5 to 15. Try again: ");
					a = hi.nextInt();
				}
				
				for(idx=0; idx<arraySize; )
				{
					dynamicNo = hello.nextInt(a)*3;
					if (dynamicNo>=10 && dynamicNo<=30)
					{
						Ses1[idx] = dynamicNo;
						idx++;
					}
				}
				
				for (idx=0; idx<arraySize; idx++)
				{
					Ses2[idx]=Ses1[idx]-a;
					
					if (Ses2[idx]>=a)
						++dySize;
				}
				
				Ses3=new int[dySize];
				
				for (idx=0, dyIdx=0;idx<arraySize;idx++)
				{
					if (Ses2[idx]>=a)
					{
						Ses3[dyIdx]=Ses2[idx];
						++dyIdx;
					}
				}
				
				System.out.print("\n Array A values: ");
				for (int Array1 : Ses1)
					System.out.print(Array1 + " ");
				
				System.out.print("\n Array B values: ");
				for (int Array2 : Ses2)
					System.out.print(Array2 + " ");
				
				System.out.print("\n Array C values: ");
				for (int Array3 : Ses3)
				{
					sum += Array3;
					System.out.print(Array3 + " ");
				}
				
				System.out.printf("\n Mean of the third array values: %.2f", (double) sum/Ses3.length);
				
				System.out.print("\nType 1 to continue, any number to stop: ");
				welcome = hi.nextInt();
				
				System.out.println();
				
		} while (welcome == 1);
			
		hi.close();
	}

}
	
}
