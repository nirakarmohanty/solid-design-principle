package com.nirakar.java.solid.design.isp.noncompliant;

public class CustomerService implements FoodOrderService {

    //Add constructor
    public CustomerService() {
        System.out.println("CustomerService created");
    }

    @Override
    public String getMenu() {
        return "Menu: Pizza, Burger, Pasta, Salad";
    }

    @Override
    public String placeOrder() {
        return "Order: Pizza, Burger, Pasta, Salad";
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
