package ShapesTest;

import java.util.*;

public class TestShapes {
    
    public static void main (String[]args) {

    Scanner POL = new Scanner(System.in);
    System.out.print("java TestShapes ");
    int numOfSides = POL.nextInt();

    Shapes SH = null;

    if(numOfSides == 2) {
        int length = POL.nextInt();
        int width = POL.nextInt();
        if (length == width) {
            SH = new Square(length);
        } else {
            SH = new Rectangle(length, width);
        }
    } else {
        switch (numOfSides) {
            case 1:
                int radius = POL.nextInt();
                SH = new Circle(radius);
                break;
            case 3:
                int side1 = POL.nextInt();
                int side2 = POL.nextInt();
                int side3 = POL.nextInt();
                SH = new Triangle(side1, side2, side3);
                break;
            default:
                System.out.println("Invalid shape.");
                return;
        }
    }
        SH.getDetails();
        POL.close();
    }
}

