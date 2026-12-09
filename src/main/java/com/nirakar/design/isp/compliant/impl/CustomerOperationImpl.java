package com.nirakar.design.isp.compliant.impl;

import main.java.design.isp.compliant.CustomerOperation;

public class CustomerOperationImpl implements CustomerOperation {
    @Override
    public String viewMenu() {
        return "Viewing menu from the restaurant.";
    }

    @Override
    public String placeOrder() {
        return "Placing order for the selected items.";
    }

    @Override
    public String cancelOrder() {
        return "Customer is canceling the order.";
    }


}
