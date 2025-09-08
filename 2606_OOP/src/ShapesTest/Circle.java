package ShapesTest;

class Circle implements Shapes {
    private final float PI = 3.14f;
    private final int radius;

    public Circle(int radius) {
        this.radius = radius;
    }

    @Override
    public double getPerimeter() {
        return 2*PI*radius;
    }

    @Override
    public double getArea() {
        return PI*Math.pow(radius,2);
    }

    @Override
    public void getDetails() {
        System.out.println("Type: Circle");
        System.out.println("Radius: " + radius);
        System.out.println("Perimeter: " + getPerimeter());
        System.out.println("Area: " + getArea());
    }
}


