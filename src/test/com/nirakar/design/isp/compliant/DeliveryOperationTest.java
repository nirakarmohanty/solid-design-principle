package test.java.design.isp.compliant;

import main.java.design.isp.compliant.DeliveryOperation;
import main.java.design.isp.compliant.impl.DeliveryOperationImpl;
import org.junit.jupiter.api.Test;

class DeliveryOperationTest {

    @Test
    void testDeliveryOperation() {
        DeliveryOperation deliveryOperation = new DeliveryOperationImpl();
        deliveryOperation.trackOrder("Order1");
        deliveryOperation.deliverOrder("Order1");
    }
}
