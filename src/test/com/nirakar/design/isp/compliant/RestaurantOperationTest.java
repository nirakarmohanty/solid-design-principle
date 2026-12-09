package test.java.design.isp.compliant;

import main.java.design.isp.compliant.RestaurantOperation;
import main.java.design.isp.compliant.impl.RestaurantOperationImpl;
import org.junit.jupiter.api.Test;

class RestaurantOperationTest {

    @Test
    void testRestaurantOperation() {
        RestaurantOperation restaurantOperation = new RestaurantOperationImpl();
        restaurantOperation.prepareOrder("Order1");
        restaurantOperation.serveOrder("Order1");
    }
}
