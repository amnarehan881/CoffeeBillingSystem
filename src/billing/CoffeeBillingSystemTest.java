package billing;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class CoffeeBillingSystemTest {

    private CoffeeBillingSystem system;

    @Before
    public void setUp() {
        system = new CoffeeBillingSystem();
    }

    @Test
    public void testCalculatePrice_EspressoSmall() {
        // Scenario 1: ESPRESSO (200) + SMALL (0) = 200
        int price = system.calculatePrice("ESPRESSO", "SMALL");
        assertEquals("Base price for Small Espresso is incorrect.", 200, price);
    }

    @Test
    public void testCalculatePrice_LatteLarge() {
        // Scenario 2: LATTE (300) + LARGE (100) = 400
        int price = system.calculatePrice("LATTE", "LARGE");
        assertEquals("Price for Large Latte calculation failed.", 400, price);
    }

    @Test
    public void testCalculatePrice_CappuccinoMedium() {
        // Scenario 3: CAPPUCCINO (350) + MEDIUM (50) = 400
        int price = system.calculatePrice("CAPPUCCINO", "MEDIUM");
        assertEquals("Price for Medium Cappuccino calculation failed.", 400, price);
    }

    @Test
    public void testCalculateTotal_Calculation() {
        // Scenario 4: Price 300, Quantity 2  Total should be 600
        int result = system.calculateTotal(300, 2);
        assertEquals("Total billing calculation failed for valid positive numbers.", 600, result);
    }

    @Test
    public void testCalculateTotal_LargeQuantity() {
        // Scenario 5: Price 200, Quantity 10  Total should be 2000
        int result = system.calculateTotal(200, 10);
        assertEquals("Total billing calculation failed for large quantity.", 2000, result);
    }
}