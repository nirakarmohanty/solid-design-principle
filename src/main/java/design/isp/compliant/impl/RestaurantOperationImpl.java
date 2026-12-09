package main.java.design.isp.compliant.impl;

import main.java.design.isp.compliant.RestaurantOperation;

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
