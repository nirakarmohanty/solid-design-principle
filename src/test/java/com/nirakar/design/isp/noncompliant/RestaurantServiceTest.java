package com.nirakar.design.isp.noncompliant;

import org.junit.jupiter.api.Test;

class RestaurantServiceTest {

    @Test
    void testRestaurantService() {
        RestaurantService restaurantService = new RestaurantService();
        restaurantService.notifyRestaurant();
        restaurantService.assignDeliveryAgent();
    }
}



