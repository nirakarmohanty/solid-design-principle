package com.nirakar.java.solid.design.isp.compliant.impl;

import com.nirakar.java.solid.design.isp.compliant.RestaurantOperation;

public class RestaurantOperationImpl implements RestaurantOperation {
    @Override
    public String notifyRestaurant() {
        return "Notifying the restaurant about the new order.";
    }

    @Override
    public String updateKitchenStatus() {
        return "Updating the kitchen status for the order preparation.";
    }
}
