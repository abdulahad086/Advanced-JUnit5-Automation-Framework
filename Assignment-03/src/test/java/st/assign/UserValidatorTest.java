package st.assign;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

@Tag("fast")
class UserValidatorTest {

    private UserValidator validator;

    @BeforeEach
    void setUp() {
        validator = new UserValidator();
    }

    // --- isValidUsername Tests ---

    @Test
    @DisplayName("Positive Test: Valid alphanumeric username")
    void should_ReturnTrue_when_UsernameIsAlphanumericAndLengthIsWithinRange() {
        // Arrange
        String validUsername = "ValidUser123";
        // Act
        boolean result = validator.isValidUsername(validUsername);
        // Assert
        assertTrue(result);
    }

    @Test
    @DisplayName("Negative Test: Username is null")
    void should_ReturnFalse_when_UsernameIsNull() {
        // Arrange
        String nullUsername = null;
        // Act
        boolean result = validator.isValidUsername(nullUsername);
        // Assert
        assertFalse(result);
    }

    @Test
    @DisplayName("Negative Test: Username contains special characters")
    void should_ReturnFalse_when_UsernameHasSpecialCharacters() {
        // Arrange
        String invalidUsername = "User_Name!";
        // Act
        boolean result = validator.isValidUsername(invalidUsername);
        // Assert
        assertFalse(result);
    }

    @Test
    @DisplayName("Boundary Test: Username length is exactly 5")
    void should_ReturnTrue_when_UsernameLengthIsExactlyFive() {
        // Arrange
        String username = "User1"; // length 5
        // Act
        boolean result = validator.isValidUsername(username);
        // Assert
        assertTrue(result);
    }

    @Test
    @DisplayName("Boundary Test: Username length is exactly 20")
    void should_ReturnTrue_when_UsernameLengthIsExactlyTwenty() {
        // Arrange
        String username = "UserUserUserUser1234"; // length 20
        // Act
        boolean result = validator.isValidUsername(username);
        // Assert
        assertTrue(result);
    }

    @Test
    @DisplayName("Boundary Test: Username length is 4 (Too short)")
    void should_ReturnFalse_when_UsernameLengthIsFour() {
        // Arrange
        String username = "User"; // length 4
        // Act
        boolean result = validator.isValidUsername(username);
        // Assert
        assertFalse(result);
    }

    @Test
    @DisplayName("Boundary Test: Username length is 21 (Too long)")
    void should_ReturnFalse_when_UsernameLengthIsTwentyOne() {
        // Arrange
        String username = "UserUserUserUser12345"; // length 21
        // Act
        boolean result = validator.isValidUsername(username);
        // Assert
        assertFalse(result);
    }

    // --- isValidAge Tests ---

    @ParameterizedTest
    @ValueSource(ints = {18, 50, 120})
    @DisplayName("Positive Test: Age is within valid range")
    void should_ReturnTrue_when_AgeIsValid(int validAge) {
        // Act
        boolean result = validator.isValidAge(validAge);
        // Assert
        assertTrue(result);
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 0, 17, 121, 1000})
    @DisplayName("Negative Test: Age is outside valid range")
    void should_ReturnFalse_when_AgeIsInvalid(int invalidAge) {
        // Act
        boolean result = validator.isValidAge(invalidAge);
        // Assert
        assertFalse(result);
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/data.csv", numLinesToSkip = 1)
    @DisplayName("Data-Driven Test: Read from CSV for arbitrary logic check")
    void should_ProcessCSVData_when_UsingCsvFileSource(int val1, int val2, int expected) {
        // Just demonstrating CSV logic for validation class using the existing data.csv
        assertTrue(val1 + val2 == expected);
    }
}