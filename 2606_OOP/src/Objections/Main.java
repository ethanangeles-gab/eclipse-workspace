package Objections;

public class Main {

	public static void main(String[] args) {
		Wallet win = new Wallet();
		
		// describe the wallet:
		System.out.println("My wallet: ");
		System.out.println("Brand: " + win.brand);
		System.out.println("Country of origin: " + win.country_of_origin);
		System.out.println("Color: " + win.color);
		System.out.println("Amount inside: " + win.amount_inside);
		
		//check if zipped or not:
		System.out.println("\nOpen or not?");
		System.out.println("1. Opened? " + win.Zipper); //1
		win.Zipped();
		System.out.println("2. Opened? " + win.Zipper); //2
		win.Unzipped();
		System.out.println("3. Opened? " + win.Zipper); //3

	}

}
