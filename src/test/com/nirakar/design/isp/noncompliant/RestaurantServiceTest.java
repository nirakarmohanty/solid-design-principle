package test.java.design.isp.noncompliant;

import main.java.design.isp.noncompliant.RestaurantService;
import org.junit.jupiter.api.Test;
package test.java.design.isp.compliant;
class RestaurantServiceTest {

    @Test
    void testRestaurantService() {
        RestaurantService restaurantService = new RestaurantService();
        restaurantService.prepareOrder("Order1");
        restaurantService.serveOrder("Order1");
    }
}

import main.java.design.isp.compliant.CustomerOperation;
import main.java.design.isp.compliant.impl.CustomerOperationImpl;
import org.junit.jupiter.api.Test;

class CustomerOperationTest {

    @Test
    void testCustomerOperation() {
        CustomerOperation customerOperation = new CustomerOperationImpl();
        customerOperation.placeOrder("Order1");
        customerOperation.cancelOrder("Order1");
    }
}
