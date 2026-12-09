package com.nirakar.design.isp.noncompliant;

import org.junit.jupiter.api.Test;

class CustomerServiceTest {

    @Test
    void testCustomerService() {
        CustomerService customerService = new CustomerService();
        customerService.placeOrder();
        customerService.cancelOrder();
    }
}
