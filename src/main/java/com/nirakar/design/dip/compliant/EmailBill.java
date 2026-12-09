package com.nirakar.design.dip.compliant;
/**
 * EmailBill class that implements the BillGenerator interface.
 * It provides the implementation for generating a bill and sending it through email.
 */
public class EmailBill implements BillDelivery {

    @Override
    public void deliverBill() {
        System.out.println("Generating bill and sending through email...");
    }
}
