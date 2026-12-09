package com.nirakar.design.isp.compliant;


import com.nirakar.design.isp.compliant.impl.RestaurantOperationImpl;
import org.junit.jupiter.api.Test;

class RestaurantOperationTest {

    @Test
    void testRestaurantOperation() {
        RestaurantOperation restaurantOperation = new RestaurantOperationImpl();
        restaurantOperation.notifyRestaurant();
        restaurantOperation.updateKitchenStatus();
    }
}
