package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    @DisplayName("add: эерэг тоонууд")
    void addPositive() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    @DisplayName("add: сөрөг тоо")
    void addNegative() {
        assertEquals(-1, calc.add(2, -3));
    }

    @Test
    @DisplayName("subtract: энгийн тохиолдол")
    void subtractBasic() {
        assertEquals(4, calc.subtract(7, 3));
    }

    @Test
    @DisplayName("subtract: үр дүн сөрөг")
    void subtractNegativeResult() {
        assertEquals(-4, calc.subtract(3, 7));
    }

    @Test
    @DisplayName("multiply: хоёр эерэг тоо")
    void multiplyPositiveNumbers() {
        assertEquals(24, calc.multiply(6, 4));
    }

    @Test
    @DisplayName("multiply: тэгээр үржүүлэх")
    void multiplyByZero() {
        assertEquals(0, calc.multiply(9, 0));
    }

    @Test
    @DisplayName("multiply: эсрэг тэмдэгтэй тоонууд")
    void multiplyWithNegativeFactor() {
        assertEquals(-15, calc.multiply(-3, 5));
    }

    @Test
    @DisplayName("divide: үлдэгдэлгүй хуваах")
    void divideEvenly() {
        assertEquals(5, calc.divide(10, 2));
    }

    @Test
    @DisplayName("divide: сөрөг ноогдворын бутархай хэсгийг хасах")
    void divideTruncatesTowardZero() {
        assertEquals(-3, calc.divide(-7, 2));
    }

    @Test
    @DisplayName("divide: сөрөг хуваагчаар хуваах")
    void divideByNegativeDivisor() {
        assertEquals(-3, calc.divide(7, -2));
    }

    @Test
    @DisplayName("divide: тэгийг хуваах")
    void divideZeroByNonzero() {
        assertEquals(0, calc.divide(0, 5));
    }

    @Test
    @DisplayName("divide: тэгээр хуваахад алдаа өгөх")
    void divideByZeroThrows() {
        IllegalArgumentException error = assertThrows(
                IllegalArgumentException.class, () -> calc.divide(10, 0));
        assertEquals("0-д хуваах боломжгүй", error.getMessage());
    }

    @Test
    @DisplayName("percentOf: бутархай хувь")
    void percentOfFractionalResult() {
        assertEquals(12.5, calc.percentOf(1, 8), 0.000001);
    }

    @Test
    @DisplayName("percentOf: хуваагч тэг")
    void percentOfZeroDivisor() {
        assertEquals(0.0, calc.percentOf(10, 0), 0.000001);
    }

    @Test
    @DisplayName("percentOf: хүртвэр тэг")
    void percentOfZeroNumerator() {
        assertEquals(0.0, calc.percentOf(0, 5), 0.000001);
    }

    @Test
    @DisplayName("percentOf: сөрөг хувь")
    void percentOfNegativeResult() {
        assertEquals(-25.0, calc.percentOf(-1, 4), 0.000001);
    }
}
