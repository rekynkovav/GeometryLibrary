package suveren;

public class Triangle implements Shape {
    private double sideA;
    private double sideB;
    private double sideC;

    public Triangle(double sideA, double sideB, double sideC) {
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
    }

    @Override
    public double square() {
        double p = (sideA + sideB + sideC) / 2;
        double sqrt = Math.sqrt((p * (p - sideA) * (p - sideB) * (p - sideC)));
        return sqrt;
    }

    @Override
    public double perimeter() {
        return sideA + sideB + sideC;
    }
}
