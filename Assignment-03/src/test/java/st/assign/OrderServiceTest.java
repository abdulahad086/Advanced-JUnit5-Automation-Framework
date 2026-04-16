package st.assign;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

@Tag("integration")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class OrderServiceTest {

    private OrderService orderService;
    private UserValidator validator;

    @BeforeAll
    static void initializeExcel() throws Exception {
        java.io.File file = new java.io.File("src/test/resources/TestData.xlsx");
        if (file.exists()) return;
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Data");
        
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("Category");
        header.createCell(1).setCellValue("Username");
        header.createCell(2).setCellValue("Age");
        header.createCell(3).setCellValue("ItemCount");
        header.createCell(4).setCellValue("Price");
        header.createCell(5).setCellValue("ExpectedResult");
        
        Row row1 = sheet.createRow(1);
        row1.createCell(0).setCellValue("Valid"); row1.createCell(1).setCellValue("John"); row1.createCell(2).setCellValue(25); row1.createCell(3).setCellValue(2); row1.createCell(4).setCellValue(100.0); row1.createCell(5).setCellValue(true);
        
        Row row2 = sheet.createRow(2);
        row2.createCell(0).setCellValue("Invalid"); row2.createCell(1).setCellValue("Mike"); row2.createCell(2).setCellValue(15); row2.createCell(3).setCellValue(1); row2.createCell(4).setCellValue(50.0); row2.createCell(5).setCellValue(false);
        
        Row row3 = sheet.createRow(3);
        row3.createCell(0).setCellValue("Edge"); row3.createCell(1).setCellValue("Anna"); row3.createCell(2).setCellValue(18); row3.createCell(3).setCellValue(10); row3.createCell(4).setCellValue(0.0); row3.createCell(5).setCellValue(false);
        
        Row row4 = sheet.createRow(4);
        row4.createCell(0).setCellValue("Stress"); row4.createCell(1).setCellValue("Tom"); row4.createCell(2).setCellValue(100); row4.createCell(3).setCellValue(1000); row4.createCell(4).setCellValue(5000.0); row4.createCell(5).setCellValue(true);
        
        java.io.FileOutputStream out = new java.io.FileOutputStream(file);
        workbook.write(out);
        out.close();
        workbook.close();
    }

    @BeforeEach
    void setUp() {
        orderService = new OrderService();
        validator = new UserValidator();
    }

    @Test
    @DisplayName("Negative Test: Null Cart")
    void should_ReturnFalse_when_CartIsNull() {
        assertFalse(orderService.processOrder(null, validator, 25));
    }

    @Test
    @DisplayName("Negative Test: Empty Cart")
    void should_ReturnFalse_when_CartIsEmpty() {
        Cart empty = new Cart();
        assertFalse(orderService.processOrder(empty, validator, 25));
    }

    @Test
    @DisplayName("Negative Test: Invalid Age")
    void should_ReturnFalse_when_AgeIsUnderage() {
        Cart cart = new Cart();
        cart.addItem(new Item("Pen", 1.0));
        assertFalse(orderService.processOrder(cart, validator, 15)); // < 18
    }

    @Test
    @DisplayName("Positive Test: Valid Order Processing")
    void should_ReturnTrue_when_ValidCartAndValidAge() {
        Cart cart = new Cart();
        cart.addItem(new Item("Book", 10.0));
        assertTrue(orderService.processOrder(cart, validator, 30));
    }

    @Test
    @DisplayName("Negative Test: Zero Priced Total Cart Validated")
    void should_ReturnFalse_when_CartTotalIsZero() {
        Cart cart = new Cart();
        cart.addItem(new Item("Free Sample", 0.0));
        assertFalse(orderService.processOrder(cart, validator, 20));
    }

    @Test
    @DisplayName("Edge Case Test: Maximum Age Allowed")
    void should_ReturnTrue_when_AgeAllowedMaximum120() {
        Cart cart = new Cart();
        cart.addItem(new Item("Antique", 500.0));
        assertTrue(orderService.processOrder(cart, validator, 120));
    }

    // --- Excel Data-Driven Tests ---

    static Stream<Object[]> excelDataProvider() throws Exception {
        List<Object[]> dataList = new ArrayList<>();
        // Load the Excel file from test resources dynamically generated
        java.io.File file = new java.io.File("src/test/resources/TestData.xlsx");
        if (!file.exists()) return Stream.empty();
        
        Workbook workbook = new XSSFWorkbook(new java.io.FileInputStream(file));
        Sheet sheet = workbook.getSheetAt(0); // Take first sheet
        
        // Assume Excel format: Category, Username, Age, CartItemCount, CartTotalPrice, ExpectedResult
        // Start from row 1 to skip header
        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
            Row row = sheet.getRow(i);
            if (row == null) continue;
            
            String category = row.getCell(0).getStringCellValue();
            String username = row.getCell(1).getStringCellValue();
            int age = (int)row.getCell(2).getNumericCellValue();
            int itemCount = (int)row.getCell(3).getNumericCellValue();
            double price = row.getCell(4).getNumericCellValue();
            boolean expected = row.getCell(5).getBooleanCellValue();
            
            dataList.add(new Object[]{category, username, age, itemCount, price, expected});
        }
        workbook.close();
        
        return dataList.stream();
    }

    @ParameterizedTest(name = "[{index}] Category: {0}")
    @MethodSource("excelDataProvider")
    @DisplayName("Excel Test: Process combinations based on Data.xlsx sheets")
    @Order(10)
    void should_EvaluateOrder_when_ReceivingExcelRowFields(
            String category, String username, int age, int itemCount, double price, boolean expectedResult) {
        
        // Arrange
        Cart cart = new Cart();
        for (int i = 0; i < itemCount; i++) {
            cart.addItem(new Item("SimulatedItem", price / itemCount));
        }

        // Act
        boolean actualResult = orderService.processOrder(cart, validator, age);

        // Assert
        assertEquals(expectedResult, actualResult);
    }
}