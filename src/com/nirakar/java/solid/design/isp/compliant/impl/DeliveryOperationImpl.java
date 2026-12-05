package com.nirakar.java.solid.design.isp.compliant.impl;

import com.nirakar.java.solid.design.isp.compliant.DeliveryOperation;

public class DeliveryOperationImpl implements DeliveryOperation {
    @Override
    public String assignDeliveryAgent() {
        return "Assigning a delivery agent to the order.";
    }

    @Override
    public String updateDeliveryStatus() {
        return "Updating the delivery status of the order.";
    }
}
