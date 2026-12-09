package com.nirakar.design.srp;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InventoryServiceTest {

    @Test
    void testIsAvailable_ValidProduct() {
        InventoryService inventoryService = new InventoryService();
        assertTrue(inventoryService.isAvailable("Product1"));
    }

    @Test
    void testIsAvailable_InvalidProduct() {
        InventoryService inventoryService = new InventoryService();
        Exception exception = assertThrows(IllegalArgumentException.class, () -> inventoryService.isAvailable(""));
        assertEquals("Invalid product", exception.getMessage());
    }
}
