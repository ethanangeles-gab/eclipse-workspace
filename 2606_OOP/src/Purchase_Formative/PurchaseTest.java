package Purchase_Formative;

import java.util.*;

public class PurchaseTest {
    public static void main(String[] args) {
        Purchase P = new Purchase();
        Scanner s = new Scanner (System.in);
        System.out.println("------------------------Configuration: <Default>------------------------");
        System.out.print("Enter the name of product you are purchasing: ");
        String itemName = s.nextLine();

        System.out.print("Enter the quantity and price separated by a space: ");
        int itemQuantity = s.nextInt();
        double itemPrice = s.nextDouble();

        P.setItemName(itemName);
        P.setTotalCost(itemQuantity, itemPrice);

        System.out.println("You are purchasing " + itemQuantity + " bag(s)" + " at " + itemPrice + " each.");
        System.out.println("Amount due is " + P.getTotalCost() + ".");
    }
}
