package com.nirakar.java.solid.design.isp.noncompliant;

public class RestaurantService implements FoodOrderService {

    //Add constructor
    public RestaurantService() {
        System.out.println("RestaurantService created");
    }

    @Override
    public String getMenu() {return ""; }

    @Override
    public String placeOrder() {
        return "";
    }

    @Override
    public String notifyRestaurant() {
        return "Accepted Order: Pizza, Burger, Pasta, Salad";
    }

    @Override
    public String updateKitchenStatus() {
        return "Preparing Order: Pizza, Burger, Pasta, Salad";
    }

    @Override
    public String assignDeliveryAgent() {
        return "";
    }

    @Override
    public String updateDeliveryStatus() {
        return "";
    }

    @Override
    public String cancelOrder() {
        return "";
    }
}
