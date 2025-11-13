import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    @Test
    public void testAddValues() {
        double result = Calculator.addValues(12, 4);
        assertEquals(16, result);
    }

    @Test
    public void testSubValues() {
        double result = Calculator.subtractValues(12, 4);
        assertEquals(8, result);
    }

    @Test
    public void testMultValues() {
        double result = Calculator.multiplyValues(12, 4);
        assertEquals(48, result);
    }

    @Test
    public void testDivValues() {
        double result = Calculator.divideValues(12, 4);
        assertEquals(3, result);
    }
}