package btech.arithmetic;

public class MyMath {

    public static double add(double a, double b) {
        return a + b;
    }

    public static double sub(double a, double b) {
        return a - b;
    }

    public static double mul(double a, double b) {
        return a * b;
    }

    public static double div(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero!");
        }
        return a / b;
    }

    public static double mod(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot perform modulus with zero!");
        }
        return a % b;
    }
}
