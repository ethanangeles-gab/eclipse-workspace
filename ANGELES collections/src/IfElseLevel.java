import java.util.Scanner;
public class IfElseLevel {

	public static void main(String[] args) {
		/* Analysis:
		 * Input - units (u)
		 * Output - level (f,so,j,se)
		 * 
		 * Algo:
		 * 1. get input
		 * 2. pseudocoding
		 * if (u<32)
		 * 		display "freshman"
		 * if (u>=32 and u <=63)
		 * 		display "sophomore"
		 * if (u>=64 and u <=95)
		 * 		display "junior"
		 * if (u>=96)
		 * 		display "senior"
		 */
		
			Scanner in = new Scanner (System.in);
			int u;
			System.out.print("Enter the number of units: ");
			u=in.nextInt();
			//process and display
			if (u<32)
			{System.out.println("Freshman!");
				System.out.println("Welcome to CICS!");}
			if (u>=32 && u<=63)
				System.out.println("Sophomore!");
			if (u>=64 && u<=95)
				System.out.println("Junior!");
			if (u>=96)
			{System.out.println("Senior");
				System.out.println("Congratulations!");}
	}

}
