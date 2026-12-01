package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private static final double DELTA = 1e-9;

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    // checks a sum of 2 numbers (positive, negative, decimal)
    @ParameterizedTest
    @CsvSource({
            "2, 3, 5",
            "-2, -3, -5",
            "-2, 5, 3",
            "7, 0, 7",
            "0, 0, 0",
            "0.1, 0.2, 0.3",
            "1.5, 2.5, 4"
    })
    void addReturnsSum(double a, double b, double expected) {
        assertEquals(expected, calculator.add(a, b), DELTA);
    }

    // checks whether the subtraction is performed correctly (so a-b is not equal to b-a and general results)
    @ParameterizedTest
    @CsvSource({
            "5, 3, 2",
            "3, 5, -2",
            "-3, -5, 2",
            "0, 4, -4",
            "2.5, 0.5, 2"
    })
    void subtractReturnsDifference(double a, double b, double expected) {
        assertEquals(expected, calculator.subtract(a, b), DELTA);
    }

    // checks product for all signs combinations, mult by zero, with decimals
    @ParameterizedTest
    @CsvSource({
            "3, 4, 12",
            "-3, 4, -12",
            "3, -4, -12",
            "-3, -4, 12",
            "5, 0, 0",
            "2.5, 4, 10",
            "0.5, 0.5, 0.25"
    })
    void multiplyReturnsProduct(double a, double b, double expected) {
        assertEquals(expected, calculator.multiply(a, b), DELTA);
    }

    // checks whether the division is performed correctly for decimal, signed and divided by zero
    @ParameterizedTest
    @CsvSource({
            "10, 2, 5",
            "7, 2, 3.5",
            "1, 3, 0.3333333333333333",
            "-9, 3, -3",
            "1, 0.5, 2",
            "0, 5, 0"
    })
    void divideReturnsQuotient(double a, double b, double expected) {
        assertEquals(expected, calculator.divide(a, b), DELTA);
    }

    // division by zero must throw an IllegalArgumentException.
    @Test
    void divideByZeroThrows() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(5, 0));
    }

    // zero by zero division also throws IllegalArgumentException
    @Test
    void divideZeroByZeroThrows() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(0, 0));
    }

    // check if all positive with negative, decimal and zeros combinations work
    @ParameterizedTest
    @CsvSource({
            "2, 10, 1024",
            "1.5, 2, 2.25",
            "-2, 3, -8",
            "-2, 2, 4",
            "0, 5, 0",
            "5, 0, 1",
            "-3, 0, 1",
            "0, 0, 1",
            "2, -2, 0.25",
            "10, -1, 0.1",
            "-2, -1, -0.5"
    })
    void powerReturnsResult(double base, int exponent, double expected) {
        assertEquals(expected, calculator.power(base, exponent), DELTA);
    }

    // checks whether 0^(-1) (division by zero) throws an IllegalArgumentException.
    @Test
    void powerZeroToNegativeThrows() {
        assertThrows(IllegalArgumentException.class, () -> calculator.power(0, -1));
    }

    // checks whether sqrt is performed correctly on positive integers, decimals and zero.
    @ParameterizedTest
    @CsvSource({
            "16, 4",
            "2, 1.4142135623730951",
            "0, 0",
            "0.25, 0.5"
    })
    void sqrtReturnsRoot(double x, double expected) {
        assertEquals(expected, calculator.sqrt(x), DELTA);
    }

    // for a<0 shoulr throw IllegalArgumentException
    @Test
    void sqrtNegativeThrows() {
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(-4));
    }

    // checks basic integer cases and maximum case
    @ParameterizedTest
    @CsvSource({
            "0, 1",
            "1, 1",
            "5, 120",
            "10, 3628800",
            "20, 2432902008176640000"
    })
    void factorialReturnsProduct(int n, long expected) {
        assertEquals(expected, calculator.factorial(n));
    }

    // for a<0 should throw IllegalArgumentException
    @Test
    void factorialNegativeThrows() {
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(-1));
    }

    // for a>20 should throw ArithmeticException as it is too big.
    @Test
    void factorialOverflowThrows() {
        assertThrows(ArithmeticException.class, () -> calculator.factorial(21));
        assertThrows(ArithmeticException.class, () -> calculator.factorial(100));
    }
}
