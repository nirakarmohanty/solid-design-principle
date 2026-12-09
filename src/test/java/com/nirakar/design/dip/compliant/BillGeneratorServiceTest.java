package com.nirakar.design.dip.compliant;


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
        billGeneratorService.generateBill();
        verify(billDelivery).deliverBill();
    }
}
