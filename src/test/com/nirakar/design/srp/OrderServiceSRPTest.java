
    @Test
    void testProcessOrder_ProductNotAvailable() {
        when(inventoryService.isAvailable("Product1")).thenReturn(false);

        orderServiceSRP.processOrder("Product1");

        verifyNoInteractions(taxService);
        verifyNoInteractions(emailService);
    }
}
package test.java.design.srp;

import main.java.design.srp.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;

class OrderServiceSRPTest {

    private InventoryService inventoryService;
    private TaxService taxService;
    private EmailService emailService;
    private OrderServiceSRP orderServiceSRP;

    @BeforeEach
    void setUp() {
        inventoryService = mock(InventoryService.class);
        taxService = mock(TaxService.class);
        emailService = mock(EmailService.class);
        orderServiceSRP = new OrderServiceSRP(inventoryService, taxService, emailService);
    }

    @Test
    void testProcessOrder_ProductAvailable() {
        when(inventoryService.isAvailable("Product1")).thenReturn(true);

        orderServiceSRP.processOrder("Product1");

        verify(taxService).taxCalculation("Product1");
        verify(emailService).sendOrderConfirmation("Product1");
    }
