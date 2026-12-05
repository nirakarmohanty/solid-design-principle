package com.nirakar.java.solid.design.isp.noncompliant;

public class DeliveryService implements FoodOrderService{
    //Add constructor
    public DeliveryService() {
        System.out.println("DeliveryService created");
    }
    @Override
    public String getMenu() {
        return "";
    }

    @Override
    public String placeOrder() {
        return "";
    }

    @Override
    public String notifyRestaurant() {
        return "";
    }

    @Override
    public String updateKitchenStatus() {
        return "";
    }

    @Override
    public String assignDeliveryAgent() {
        return "Order Ready : Pizza, Burger, Pasta, Salad";
    }

    @Override
    public String updateDeliveryStatus() {
        return "Delivering Order: Pizza, Burger, Pasta, Salad";
    }

    @Override
    public String cancelOrder() {
        return "";
    }
}
