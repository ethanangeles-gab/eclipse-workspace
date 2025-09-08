package testICS2602;
import java.util.*;

public class FutureInterests {
	//future value computation
	 public static double FIRComp(double P, double AIR, int mo) {
	        double MIR = AIR / 12;
	        double fV = P * Math.pow(1 + MIR, mo);
	        return fV;
	    }

	//call for amounts for year
    public static void main(String[] args) {
        Scanner bank = new Scanner(System.in);
        System.out.println("This program will input the following future investment amounts.");
        System.out.print("Investment: ");
        double P = bank.nextDouble();
        System.out.print("Interest rate: ");
        double AIR = bank.nextDouble() / 100;
        System.out.print("Years: ");
        int YRS = bank.nextInt();
        System.out.println("Years  FIR");
        for (int n = 1; n <= YRS; n++) {
            double fV = FIRComp(P, AIR, 12 * n);
            System.out.printf("%-7d%.2f%n", n, fV);
        }
        System.out.println("THANK YOU!");
        bank.close();
        System.exit(0);
    }
}

//ANGELES