package com.nirakar.java.solid.design.isp.noncompliant;

public interface FoodOrderService {

    String getMenu();

    String placeOrder();

    String notifyRestaurant();

    String updateKitchenStatus();

    String assignDeliveryAgent();

    String updateDeliveryStatus();

    String cancelOrder();

}
