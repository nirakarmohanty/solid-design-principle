package test.java.design.dip.compliant;

import main.java.design.dip.compliant.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;

class BillGeneratorServiceTest {

    private BillDelivery billDelivery;
    private BillGeneratorService billGeneratorService;

    @BeforeEach
    void setUp() {
        billDelivery = mock(BillDelivery.class);
        billGeneratorService = new BillGeneratorService(billDelivery);
    }

    @Test
    void testGenerateBill() {
        billGeneratorService.generateBill("Bill content");
        verify(billDelivery).deliverBill("Bill content");
    }
}
