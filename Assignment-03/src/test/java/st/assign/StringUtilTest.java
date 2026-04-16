package st.assign;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@Tag("fast")
class StringUtilTest {

    private StringUtil stringUtil;

    @BeforeEach
    void setUp() {
        stringUtil = new StringUtil();
    }

    // --- reverse Tests ---

    @Test
    @DisplayName("Positive Test: Reverse a normal string")
    void should_ReturnReversedString_when_InputIsNormalString() {
        // Arrange
        String input = "hello";
        // Act
        String result = stringUtil.reverse(input);
        // Assert
        assertEquals("olleh", result);
    }

    @Test
    @DisplayName("Negative Test: Reverse a null string")
    void should_ReturnNull_when_InputIsNull() {
        // Arrange
        String input = null;
        // Act
        String result = stringUtil.reverse(input);
        // Assert
        assertNull(result);
    }

    @Test
    @DisplayName("Boundary Test: Reverse an empty string")
    void should_ReturnEmptyString_when_InputIsEmpty() {
        // Arrange
        String input = "";
        // Act
        String result = stringUtil.reverse(input);
        // Assert
        assertEquals("", result);
    }

    @Test
    @DisplayName("Edge Test: Reverse a single character string")
    void should_ReturnSameCharacter_when_InputIsSingleCharacter() {
        // Arrange
        String input = "a";
        // Act
        String result = stringUtil.reverse(input);
        // Assert
        assertEquals("a", result);
    }

    // --- isPalindrome Tests ---

    @Test
    @DisplayName("Positive Test: Valid palindrome string without spaces")
    void should_ReturnTrue_when_InputIsPalindrome() {
        // Arrange
        String input = "radar";
        // Act
        boolean result = stringUtil.isPalindrome(input);
        // Assert
        assertTrue(result);
    }

    @Test
    @DisplayName("Positive Test: Valid palindrome with mixed casing and spaces")
    void should_ReturnTrue_when_InputIsPalindromeWithSpacesAndMixedCasing() {
        // Arrange
        String input = "A man a plan a canal Panama";
        // Act
        boolean result = stringUtil.isPalindrome(input);
        // Assert
        assertTrue(result);
    }

    @Test
    @DisplayName("Negative Test: Non-palindrome string")
    void should_ReturnFalse_when_InputIsNotPalindrome() {
        // Arrange
        String input = "hello";
        // Act
        boolean result = stringUtil.isPalindrome(input);
        // Assert
        assertFalse(result);
    }

    @Test
    @DisplayName("Negative Test: Null palindrome string")
    void should_ReturnFalse_when_PalindromeInputIsNull() {
        // Arrange
        String input = null;
        // Act
        boolean result = stringUtil.isPalindrome(input);
        // Assert
        assertFalse(result);
    }

    @Test
    @DisplayName("Boundary Test: Empty string is a palindrome")
    void should_ReturnTrue_when_PalindromeInputIsEmpty() {
        // Arrange
        String input = "";
        // Act
        boolean result = stringUtil.isPalindrome(input);
        // Assert
        assertTrue(result);
    }

    @Test
    @DisplayName("Number Polindrome Test")
    void should_ReturnTrue_when_NumberStringIsPalindrome() {
        assertTrue(stringUtil.isPalindrome("12321"));
    }

    @Test
    @DisplayName("Negative Test: Reversed Number")
    void should_ReturnFalse_when_NumberStringIsNotPalindrome() {
        assertFalse(stringUtil.isPalindrome("12345"));
    }
}