package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Instructor's reference tests. Do NOT modify this file.
 * <p>
 * Put it in src/test/java/calculator and run it against your Calculator.
 * Every failing test is a rule from the specification that your own tests did not check.
 */
class CalculatorReferenceTest {

    private static final double DELTA = 1e-9;

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    // ---------------------------------------------------------------- add

    @ParameterizedTest(name = "{0} + {1} = {2}")
    @DisplayName("add: integers, negatives and zero")
    @CsvSource({
            "2, 3, 5",
            "-2, -3, -5",
            "-2, 5, 3",
            "7, 0, 7",
            "0, 0, 0"
    })
    void addIntegers(double a, double b, double expected) {
        assertEquals(expected, calculator.add(a, b), DELTA);
    }

    @Test
    @DisplayName("add: decimal numbers (0.1 + 0.2 = 0.3 within delta)")
    void addDecimals() {
        assertEquals(0.3, calculator.add(0.1, 0.2), DELTA);
        assertEquals(4.0, calculator.add(1.5, 2.5), DELTA);
    }

    // ----------------------------------------------------------- subtract

    @ParameterizedTest(name = "{0} - {1} = {2}")
    @DisplayName("subtract: argument order, negatives, decimals")
    @CsvSource({
            "5, 3, 2",
            "3, 5, -2",
            "-3, -5, 2",
            "0, 4, -4",
            "2.5, 0.5, 2"
    })
    void subtract(double a, double b, double expected) {
        assertEquals(expected, calculator.subtract(a, b), DELTA);
    }

    // ----------------------------------------------------------- multiply

    @ParameterizedTest(name = "{0} * {1} = {2}")
    @DisplayName("multiply: signs, zero, decimals")
    @CsvSource({
            "3, 4, 12",
            "-3, 4, -12",
            "3, -4, -12",
            "-3, -4, 12",
            "5, 0, 0",
            "2.5, 4, 10",
            "0.5, 0.5, 0.25"
    })
    void multiply(double a, double b, double expected) {
        assertEquals(expected, calculator.multiply(a, b), DELTA);
    }

    // ------------------------------------------------------------- divide

    @ParameterizedTest(name = "{0} / {1} = {2}")
    @DisplayName("divide: exact, non-integer results, signs, decimal divisor")
    @CsvSource({
            "10, 2, 5",
            "7, 2, 3.5",
            "1, 3, 0.3333333333333333",
            "-9, 3, -3",
            "1, 0.5, 2",
            "0, 5, 0"
    })
    void divide(double a, double b, double expected) {
        assertEquals(expected, calculator.divide(a, b), DELTA);
    }

    @Test
    @DisplayName("divide: by zero throws IllegalArgumentException")
    void divideByZeroThrows() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(5, 0));
    }

    @Test
    @DisplayName("divide: zero by zero throws IllegalArgumentException")
    void divideZeroByZeroThrows() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(0, 0));
    }

    // -------------------------------------------------------------- power

    @ParameterizedTest(name = "{0} ^ {1} = {2}")
    @DisplayName("power: positive exponents and negative bases")
    @CsvSource({
            "2, 10, 1024",
            "1.5, 2, 2.25",
            "-2, 3, -8",
            "-2, 2, 4",
            "0, 5, 0"
    })
    void powerPositiveExponent(double base, int exponent, double expected) {
        assertEquals(expected, calculator.power(base, exponent), DELTA);
    }

    @Test
    @DisplayName("power: exponent 0 gives 1")
    void powerZeroExponent() {
        assertEquals(1.0, calculator.power(5, 0), DELTA);
        assertEquals(1.0, calculator.power(-3, 0), DELTA);
    }

    @ParameterizedTest(name = "{0} ^ {1} = {2}")
    @DisplayName("power: negative exponents")
    @CsvSource({
            "2, -2, 0.25",
            "10, -1, 0.1",
            "-2, -1, -0.5"
    })
    void powerNegativeExponent(double base, int exponent, double expected) {
        assertEquals(expected, calculator.power(base, exponent), DELTA);
    }

    @Test
    @DisplayName("power: zero to a negative power throws IllegalArgumentException")
    void powerZeroToNegativeThrows() {
        assertThrows(IllegalArgumentException.class, () -> calculator.power(0, -1));
    }

    // --------------------------------------------------------------- sqrt

    @ParameterizedTest(name = "sqrt({0}) = {1}")
    @DisplayName("sqrt: perfect squares, zero, decimals")
    @CsvSource({
            "16, 4",
            "2, 1.4142135623730951",
            "0, 0",
            "0.25, 0.5"
    })
    void sqrt(double x, double expected) {
        assertEquals(expected, calculator.sqrt(x), DELTA);
    }

    @Test
    @DisplayName("sqrt: negative number throws IllegalArgumentException")
    void sqrtNegativeThrows() {
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(-4));
    }

    // ---------------------------------------------------------- factorial

    @ParameterizedTest(name = "{0}! = {1}")
    @DisplayName("factorial: 0!, 1!, typical values and the largest allowed (20!)")
    @CsvSource({
            "0, 1",
            "1, 1",
            "5, 120",
            "10, 3628800",
            "20, 2432902008176640000"
    })
    void factorial(int n, long expected) {
        assertEquals(expected, calculator.factorial(n));
    }

    @Test
    @DisplayName("factorial: negative number throws IllegalArgumentException")
    void factorialNegativeThrows() {
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(-1));
    }

    @Test
    @DisplayName("factorial: n > 20 throws ArithmeticException")
    void factorialOverflowThrows() {
        assertThrows(ArithmeticException.class, () -> calculator.factorial(21));
        assertThrows(ArithmeticException.class, () -> calculator.factorial(100));
    }
}
