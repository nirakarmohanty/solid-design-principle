package test.java.design.isp.noncompliant;

import main.java.design.isp.noncompliant.DeliveryService;
import org.junit.jupiter.api.Test;

class DeliveryServiceTest {

    @Test
    void testDeliveryService() {
        DeliveryService deliveryService = new DeliveryService();
        deliveryService.trackOrder("Order1");
        deliveryService.deliverOrder("Order1");
    }
}
