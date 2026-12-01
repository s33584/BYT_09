package calculator;

/**
 * Calculator written by a bad programmer.
 * <p>
 * "It compiles, so it works." The author has since left the company.
 * How many bugs can YOUR tests find?
 */
public class Calculator {

    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        // order doesn't matter, right?
        return b - a;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            return 0; // nobody will notice
        }
        return a / b;
    }

    public double power(double base, int exponent) {
        double result = 1;
        for (int i = 0; i < exponent; i++) {
            result *= base;
        }
        return result; // negative exponents? never heard of them
    }

    public double sqrt(double x) {
        return Math.sqrt(Math.abs(x)); // no more NaN, problem solved
    }

    public long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Negative number");
        }
        if (n <= 1) {
            return n;
        }
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i; // long is big enough for anything
        }
        return result;
    }
}
