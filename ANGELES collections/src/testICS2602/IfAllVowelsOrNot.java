package testICS2602;

import java.util.*;

public class IfAllVowelsOrNot {
	//all-vowel condition
	static boolean consecutives(String streak) {
        streak = streak.toUpperCase();
        for (int i = 0; i < streak.length(); i++) {
            char ch = streak.charAt(i);
            if (ch != 'A' && ch != 'E' && ch != 'I' && ch != 'O' && ch != 'U') {
                return false;
            }
        }
        return true;
    }
	//calling the string by main	
    public static void main(String[] args) {
        Scanner vows = new Scanner(System.in);
        System.out.println("This program shall determine if a string contains all vowels.");
        System.out.print("Write a random string = ");
        String inputString = vows.nextLine();
        boolean checks = consecutives(inputString);
        System.out.println("All vowels? Check: " + checks);
        System.out.println("THANK YOU!");
        vows.close();
        System.exit(0);
    }
}
// ANGELES