package test.java.design.isp.noncompliant;

import main.java.design.isp.noncompliant.CustomerService;
import org.junit.jupiter.api.Test;

class CustomerServiceTest {

    @Test
    void testCustomerService() {
        CustomerService customerService = new CustomerService();
        customerService.placeOrder("Order1");
        customerService.cancelOrder("Order1");
    }
}
