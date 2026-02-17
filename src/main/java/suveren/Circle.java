package suveren;

public class Circle implements Shape{
    private double radius;
    private double p = 3.14;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double perimeter() {
        return 2 * p * radius;
    }

    @Override
    public double square() {
        return 3.14 * radius;
    }


}
