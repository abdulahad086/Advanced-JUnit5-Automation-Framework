package st.assign;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@Tag("fast")
class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setup() {
        calculator = new Calculator();
    }

    @Test
    @Order(1)
    @DisplayName("Positive Test: Add two numbers")
    void should_ReturnSum_when_AddingTwoPositiveNumbers() {
        // Arrange
        int a = 5;
        int b = 10;
        // Act
        int result = calculator.add(a, b);
        // Assert
        assertEquals(15, result);
    }

    @Test
    @Order(2)
    void should_ReturnDifference_when_SubtractingNumbers() {
        // Arrange
        int a = 10;
        int b = 5;
        // Act
        int result = calculator.subtract(a, b);
        // Assert
        assertEquals(5, result);
    }

    @ParameterizedTest
    @Order(3)
    @CsvSource({
        "10, 2, 5.0",
        "9, 3, 3.0",
        "-10, 2, -5.0"
    })
    @Tag("integration")
    void should_ReturnQuotient_when_DividingValidNumbers(double a, double b, double expected) {
        // Act
        double result = calculator.divide(a, b);
        // Assert
        assertEquals(expected, result);
    }

    @Test
    @Order(4)
    void should_ThrowException_when_DividingByZero() {
        // Arrange
        double a = 10;
        double b = 0;
        
        // Act & Assert
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.divide(a, b);
        });
        assertEquals("Cannot divide by zero", exception.getMessage());
    }

    @Test
    @Order(5)
    void should_ReturnZero_when_MultiplyingByZero() { // Boundary condition
        // Arrange
        int a = 10;
        int b = 0;
        // Act
        int result = calculator.multiply(a, b);
        // Assert
        assertEquals(0, result);
    }

    @Test
    @Order(6)
    @Tag("slow")
    void should_ReturnLargeNumber_when_MultiplyingLargeNumbers() {
        // Arrange
        int a = 1000;
        int b = 1000;
        // Act
        int result = calculator.multiply(a, b);
        // Assert
        assertEquals(1000000, result);
    }

    @Test
    @Order(7)
    void should_ReturnNegativeSum_when_AddingNegativeNumbers() {
        // Arrange
        int a = -5;
        int b = -10;
        // Act
        int result = calculator.add(a, b);
        // Assert
        assertEquals(-15, result);
    }

    @Test
    @Order(8)
    void should_ReturnNegative_when_MultiplyingPositiveAndNegative() {
        // Arrange
        int a = 5;
        int b = -10;
        // Act
        int result = calculator.multiply(a, b);
        // Assert
        assertEquals(-50, result);
    }
}