import java.util.*;	
public class ISP_Problem {
	public static void main(String[] args) {
		/* Analysis
		 * Inputs: hrs, ptype(A/B/C)
		 * Output: total
		 * Pseudocode/Algo:
		 * 1. get inputs
		 * 2. 
		 * 		if (ptype=A)
		 * 			total=200+20*(hrs-30)
		 * 		if (ptype=B)
		 * 			total=495+10*(hrs-50)
		 * 		if (ptype=C)
		 * 			total=995
		 * 3. display total
		 */
			
		Scanner in = new Scanner (System.in);
		char ptype;
		double total=0,hrs=0;
		//input
		System.out.println("Enter number of hours:" );
		hrs=in.nextInt();
		System.out.println("Enter the package type(A/B/C):" );
		ptype=in.next().charAt(0);
		ptype=Character.toUpperCase(ptype); //convert to uppercase
		//process
		if(ptype=='A')
		{
			if(hrs<30)
				total=200;
			else
				total = 200+20*(hrs-30);
		}
		if(ptype=='B')
		{
			if(hrs<50)
				total=495;
			else
				total = 495+10*(hrs-50);
		}
		if(ptype=='C')
			total = 995;
		//display
		System.out.printf("Total = P%.2f\n" ,total);
	}

}
