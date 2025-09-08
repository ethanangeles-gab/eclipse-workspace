package ShapesTest;

public class Rectangle implements Shapes {

    private int length;
    private int width;

    public Rectangle (int width, int length) {
        this.width = width;
        this.length = length;
    }
    @Override
    public double getPerimeter() {
        return (2*length) + (2*width);
    }

    @Override
    public double getArea() {
        return length*width;
    }

    @Override
    public void getDetails() {
        System.out.println("Type: Rectangle");
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.println("Perimeter: " + getPerimeter());
        System.out.println("Area: " + getArea());
    }
}
