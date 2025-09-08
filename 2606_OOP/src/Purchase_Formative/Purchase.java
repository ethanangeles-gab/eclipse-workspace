package Purchase_Formative;

import java.util.*;

public class Purchase {
        private String itemName = " ";
        private double itemPrice;
        private int itemQuantity;
        private double amountDue;

        public void setItemName(String itemName) {
            this.itemName = itemName;
        }

        public void setTotalCost(int itemQuantity, double itemPrice) {
            this.itemQuantity = itemQuantity;
            this.itemPrice = itemPrice;
        }

        public String getItemName() {
            return itemName;
        }

        public double getTotalCost() {
            this.amountDue = itemQuantity * itemPrice;
            return this.amountDue;
        }

        /*  public void readInput() {
            Scanner s = new Scanner(System.in);
            System.out.println("------------------------Configuration: <Default>------------------------");
            System.out.print("Enter the name of product you are purchasing: ");
            String itemName = s.nextLine();

            System.out.print("Enter the quantity and price separated by a space: ");
            itemQuantity = s.nextInt();
            itemPrice = s.nextDouble();

        }
        public void writeOutput() {
            System.out.println("You are purchasing " + itemQuantity + " bag(s)" + " at " + itemPrice + " each.");
            System.out.println("Amount due is " + getTotalCost() + ".");
        } */
    }


