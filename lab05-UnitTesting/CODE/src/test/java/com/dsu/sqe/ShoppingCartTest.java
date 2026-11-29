package com.dsu.sqe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class ShoppingCartTest {

    private ShoppingCart cart;

    @BeforeEach
    void setUp() {
        cart = new ShoppingCart();
    }

    // TC-01
    @Test
    @DisplayName("TC-01: Adding an item increases item count")
    void addItemIncreasesCount() {

        cart.addItem("Pen", 100, 2);

        assertEquals(2, cart.getItemCount());
    }

    // TC-02
    @Test
    @DisplayName("TC-02: Adding the same item increases quantity")
    void addingSameItemIncreasesQuantity() {

        cart.addItem("Pen", 100, 2);
        cart.addItem("Pen", 100, 3);

        assertEquals(5, cart.getItemCount());
    }

    // TC-03 to TC-07
    @ParameterizedTest(name = "{0}: Invalid item details")
    @CsvSource({
            "TC-03, Pen, 0, 1",
            "TC-04, Pen, -100, 1",
            "TC-05, Pen, 100, 0",
            "TC-06, Pen, 100, -1",
            "TC-07, '', 100, 1"
    })
    void invalidItemDetailsAreRejected(
            String testId,
            String name,
            double price,
            int quantity) {

        assertThrows(
                IllegalArgumentException.class,
                () -> cart.addItem(name, price, quantity)
        );
    }

    // TC-08
    @Test
    @DisplayName("TC-08: Total price is calculated correctly")
    void totalIsCalculatedCorrectly() {

        cart.addItem("Pen", 100, 2);
        cart.addItem("Book", 200, 3);

        assertEquals(800.0, cart.getTotal(), 0.001);
    }

    // TC-09 to TC-11
    @ParameterizedTest(name = "{0}: Discount {1}% gives total {2}")
    @CsvSource({
            "TC-09, 0, 1000",
            "TC-10, 25, 750",
            "TC-11, 50, 500"
    })
    void validDiscountsAreApplied(
            String testId,
            int discount,
            double expectedTotal) {

        cart.addItem("Book", 1000, 1);

        cart.applyDiscount(discount);

        assertEquals(expectedTotal, cart.getTotal(), 0.001);
    }

    // TC-12 to TC-13
    @ParameterizedTest(name = "{0}: Invalid discount {1}%")
    @CsvSource({
            "TC-12, -1",
            "TC-13, 51"
    })
    void invalidDiscountsAreRejected(
            String testId,
            int discount) {

        assertThrows(
                IllegalArgumentException.class,
                () -> cart.applyDiscount(discount)
        );
    }

    // TC-14
    @Test
    @DisplayName("TC-14: Removing an existing item")
    void removeExistingItem() {

        cart.addItem("Pen", 100, 2);

        boolean removed = cart.removeItem("Pen");

        assertAll("Item removal",
                () -> assertEquals(true, removed),
                () -> assertEquals(0, cart.getItemCount())
        );
    }

    // TC-15
    @Test
    @DisplayName("TC-15: Removing a nonexistent item")
    void removeNonexistentItem() {

        assertEquals(false, cart.removeItem("Book"));
    }
}