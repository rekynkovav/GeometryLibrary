package suveren;

public class Rectangle implements Shape {
    private double height;
    private double width;

    public Rectangle(double height, double width) {
        this.height = height;
        this.width = width;
    }

    @Override
    public double perimeter() {
        return 2 * (width + height);
    }

    @Override
    public double square() {
        return width * height;
    }
}
