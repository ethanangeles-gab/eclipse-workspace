/**
 * 
 */
package testICS2602;
import java.util.*;
public class WhileIntro1 {
	public static void main(String[] args) {

		Scanner in=new Scanner (System.in);
			int x, y, n, ctr;
		System.out.print("Enter a and b (a<b) ");
		int a = in.nextInt();
		int b = in.nextInt();
		int p=1;
		a++;
		
		ctr=a;
		while (a<b)
		{
			if(a%8==0)
			{
				System.out.print(a+" ");
				p*=a;
			}
			a++;
		}

		System.out.println("\nproduct = "+p);
		
	}

}
