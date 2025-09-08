package ShapesEx;

public class Square implements Shapes {

    private final int side;

    public Square (int side) {
        this.side = side;
    }
    @Override
    public double getPerimeter() {
        return side*4;
    }

    @Override
    public double getArea() {
        return Math.pow(side,2);
    }

    @Override
    public void getDetails() {
            System.out.println("Type: Square");
            System.out.println("Side: " + side);
            System.out.println("Perimeter: " + getPerimeter());
            System.out.println("Area: " + getArea());
    }
}
