package com.nirakar.design.isp.noncompliant;


import org.junit.jupiter.api.Test;

class FoodOrderServiceTest {

    @Test
    void testFoodOrderService() {
        FoodOrderService foodOrderService = new RestaurantService();
        foodOrderService.notifyRestaurant();
        foodOrderService.updateKitchenStatus();
    }
}
