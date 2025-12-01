/*package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class JunitTest {
    private Calculator calc;

    @BeforeEach
    public void setUp() {
        calc = new Calculator(); // each test gets a new calculator
    }

    @Test
    public void testAddition() {
        assertEquals(12.0, calc.add(5.0, 7.0), 0.0001);
        assertEquals(20.0, calc.add(-2.5, 22.5), 0.0001);
        assertEquals(-7.0, calc.add(-3.5, -3.5), 0.0001);
    }

    @Test
    public void testSubtraction() {
        assertEquals(12.0, calc.subtract(24.0, 12.0), 0.0001);
        assertEquals(-36.0, calc.subtract(-24.0, 12.0), 0.0001);
        assertEquals(1.0, calc.subtract(-6.0, -7.0), 0.0001);
    }

    @Test
    public void testMultiplication() {
        assertEquals(12.0, calc.multiply(6.0, 2.0), 0.0001);
        assertEquals(-12.0, calc.multiply(-2.0, 6.0), 0.0001);
        assertEquals(0.0, calc.multiply(10.5, 0.0), 0.0001);
    }

    @Test
    public void testDivision() {
        assertEquals(12.5, calc.divide(25.0, 2.0), 0.0001);
        assertEquals(0.5, calc.divide(1.0, 2.0), 0.0001);
        assertEquals(-0.5, calc.divide(1.0, -2.0), 0.0001);
        assertThrows(ArithmeticException.class, () -> calc.divide(2.0, 0.0));
    }

    @Test
    public void testPower() {
        assertEquals(8.0, calc.power(2.0, 3.0), 0.0001);
        assertEquals(4.0, calc.power(16.0, 0.5), 0.0001);
        assertEquals(1.0, calc.power(0.0, 0.0), 0.0001);
        assertEquals(0.25, calc.power(2.0, -2.0), 0.0001);
    }

    @Test
    public void testLog() {
        assertEquals(1.0, calc.log(Math.E), 0.0001);
        assertEquals(0.0, calc.log(1.0), 0.0001);
        assertThrows(ArithmeticException.class, () -> calc.log(0.0));
        assertThrows(ArithmeticException.class, () -> calc.log(-10.0));
    }

    @Test
    public void testSqrt() {
        assertEquals(1.0, calc.sqrt(1.0), 0.0001);
        assertEquals(0.5, calc.sqrt(0.25), 0.0001);
        assertThrows(ArithmeticException.class, () -> calc.sqrt(-1.0));
    }

    @Test
    public void testReciprocal() {
        assertEquals(2.0, calc.reciprocal(0.5), 0.0001);
        assertEquals(-0.2, calc.reciprocal(-5.0), 0.0001);
        assertThrows(ArithmeticException.class, () -> calc.reciprocal(0.0));
    }

    @Test
    public void testFactorial() {
        assertEquals(720.0, calc.factorial(6.0), 0.0001);
        assertEquals(1.0, calc.factorial(1.0), 0.0001);
        assertThrows(ArithmeticException.class, () -> calc.factorial(1.5));
        assertThrows(ArithmeticException.class, () -> calc.factorial(-1.5));
        assertThrows(ArithmeticException.class, () -> calc.factorial(11.5));
    }

    @Test
    public void testToggleSign() {
        assertEquals(-1.0, calc.toggleSign(1.0), 0.0001);
        assertEquals(1.5, calc.toggleSign(-1.5), 0.0001);
    }
}*/