
package testICS2602;
import java.util.Scanner;

public class Test0 {

	public static void main(String[] args) {
		
		Scanner in = new Scanner (System.in);
		System.out.println ("Enter your name:");
		String name = in.nextLine();
		
		System.out.println ("Enter age: ");
		int age = in.nextInt();
		
		System.out.println("Hello, nice to meet you!");

		String str = "Roman Regins";
		System.out.println(str.substring(2,9));
		
	}

}
