package st.assign;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@Tag("fast")
class CartTest {

    private Cart cart;
    private Item item1;
    private Item item2;

    @BeforeEach
    void setUp() {
        cart = new Cart();
        item1 = new Item("Laptop", 1000.0);
        item2 = new Item("Mouse", 50.0);
    }

    // --- Item creation tests ---

    @Test
    @DisplayName("Exception Test: Item with negative price")
    void should_ThrowException_when_ItemHasNegativePrice() {
        // Arrange
        double negativePrice = -10.0;
        // Act & Assert
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Item("InvalidItem", negativePrice);
        });
        assertEquals("Price cannot be negative", exception.getMessage());
    }

    @Test
    @DisplayName("Positive Test: Item with zero price (Boundary)")
    void should_ReturnZeroPrice_when_ItemHasZeroPrice() {
        // Arrange
        Item zeroItem = new Item("Freebie", 0.0);
        // Act & Assert
        assertEquals(0.0, zeroItem.getPrice());
    }

    // --- Cart operations tests ---

    @Test
    @DisplayName("Positive Test: Add multiple items to cart")
    void should_IncreaseCount_when_AddingValidItems() {
        // Arrange
        cart.addItem(item1);
        cart.addItem(item2);
        // Act
        int count = cart.getTotalCount();
        // Assert
        assertEquals(2, count);
    }

    @Test
    @DisplayName("Negative Test: Add null item to cart")
    void should_ThrowException_when_AddingNullItem() {
        // Arrange & Act & Assert
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            cart.addItem(null);
        });
        assertEquals("Item cannot be null", exception.getMessage());
    }

    @Test
    @DisplayName("Positive Test: Calculate total price of goods")
    void should_ReturnCorrectSum_when_CalculatingTotalPrice() {
        // Arrange
        cart.addItem(item1);
        cart.addItem(item2);
        // Act
        double sum = cart.getTotalPrice();
        // Assert
        assertEquals(1050.0, sum);
    }

    @Test
    @DisplayName("Boundary Test: Total price of empty cart is 0.0")
    void should_ReturnZero_when_CartIsEmpty() {
        // Arrange
        // Cart is implicitly empty
        // Act
        double sum = cart.getTotalPrice();
        // Assert
        assertEquals(0.0, sum);
    }

    @Test
    @DisplayName("Positive Test: Clear the cart fully")
    void should_ReturnZeroCount_when_CartIsCleared() {
        // Arrange
        cart.addItem(item1);
        cart.clear();
        // Act
        int count = cart.getTotalCount();
        // Assert
        assertEquals(0, count);
    }

    @Test
    @DisplayName("Exception Test: Add multiple null items")
    void should_ThrowException_when_AddingMultipleNulls() {
        assertThrows(IllegalArgumentException.class, () -> cart.addItem(null));
        assertThrows(IllegalArgumentException.class, () -> cart.addItem(null));
    }

    @Test
    @DisplayName("Stress Test: Add 10,000 items to Cart")
    void should_HandleLargeVolume_when_AddingManyItems() {
        for (int i = 0; i < 10000; i++) {
            cart.addItem(new Item("Bulk Item", 1.5));
        }
        assertEquals(10000, cart.getTotalCount());
        assertEquals(15000.0, cart.getTotalPrice(), 0.01);
    }
}