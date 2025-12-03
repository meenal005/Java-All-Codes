package org.shapes;

public class Triangle {
    private double base;
    private double height;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    public double area() {
        return 0.5 * base * height;
    }

    // Perimeter using Pythagoras theorem: hypotenuse = sqrt(base^2 + height^2)
    public double perimeter() {
        double hyp = Math.sqrt((base * base) + (height * height));
        return base + height + hyp;
    }
}
