package com.nirakar.design.isp.noncompliant;


import org.junit.jupiter.api.Test;

class DeliveryServiceTest {

    @Test
    void testDeliveryService() {
        DeliveryService deliveryService = new DeliveryService();
        deliveryService.assignDeliveryAgent();
        deliveryService.updateDeliveryStatus();
    }
}
