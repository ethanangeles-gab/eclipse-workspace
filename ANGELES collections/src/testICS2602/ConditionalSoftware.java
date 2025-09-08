package testICS2602;
import java.util.*;

public class ConditionalSoftware {
	public static void main(String[] args) {
		Scanner in = new Scanner (System.in);
        int wt;
        char ctype = 0;
        double charge=0;
        double tcharge=0;
		 System.out.println("This program will determine...");
	     System.out.println("Input weight: ");
	     	wt = in.nextInt();
		 System.out.println("Input customer type(R/V): ");
		 	ctype=in.next().charAt(0);
		 	ctype=Character.toUpperCase(ctype);
		 	if(!(ctype=='R'||ctype=='V'))
		 		{
		 			System.out.println("Invalid customer type!");
		 			System.exit(0);
		 		}
		 	if(ctype=='R')
		 		{
		 			if(wt<=8)
		 				charge=155.75;
		 			if(wt>8||wt<32)
		 				charge=155.75 + 15.5*(wt-8);
		 			if(wt>=32||wt<=50)
		 				charge=550.60 + 18.75*(wt-32);
		 		
		 			System.out.println("Total charge is... " +charge);
		 		}
		 	
		 	else if (ctype=='V')
		 		{
		 			if(wt<=8)
		 				charge=155.75;
		 			if(wt>8||wt<32)
		 				charge=155.75 + 15.5*(wt-8);
		 			if(wt>=32||wt<=50)
		 				charge=550.60 + 18.75*(wt-32);
		 			tcharge = 0.9*charge;
		 		
		 			System.out.println("Total charge is... " +tcharge);
		 		}
	        
	}

}
