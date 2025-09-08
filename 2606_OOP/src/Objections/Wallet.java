package Objections;

public class Wallet {
	String brand = "MenBenSe";
	String country_of_origin = "Italy";
	String color = "Black/Gold";
	double amount_inside = 1200.00;
	
	static boolean Zipper = false;
	
	public static void Zipped() {
		Zipper = true;

	}
		
	public static void Unzipped() {
		Zipper = false;
	
	}

}
