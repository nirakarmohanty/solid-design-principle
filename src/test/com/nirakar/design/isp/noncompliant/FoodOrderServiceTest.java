package test.java.design.isp.noncompliant;

import main.java.design.isp.noncompliant.FoodOrderService;
import org.junit.jupiter.api.Test;

class FoodOrderServiceTest {

    @Test
    void testFoodOrderService() {
        FoodOrderService foodOrderService = new FoodOrderService();
        foodOrderService.prepareOrder("Order1");
        foodOrderService.serveOrder("Order1");
    }
}
