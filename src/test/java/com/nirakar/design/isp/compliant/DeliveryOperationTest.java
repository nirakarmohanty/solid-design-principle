package com.nirakar.design.isp.compliant;


import com.nirakar.design.isp.compliant.impl.DeliveryOperationImpl;
import org.junit.jupiter.api.Test;

class DeliveryOperationTest {

    @Test
    void testDeliveryOperation() {
        DeliveryOperation deliveryOperation = new DeliveryOperationImpl();
        deliveryOperation.assignDeliveryAgent();
        deliveryOperation.updateDeliveryStatus();
    }
}
