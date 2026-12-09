package com.nirakar.design.dip.compliant;
/**
 * WhatsAppBill class that implements the BillGenerator interface.
 * It provides the implementation for generating a bill and sending it through WhatsApp.
 */
public class WhatsAppBill implements BillDelivery {
    @Override
    public void deliverBill() {
        System.out.println("Generating bill and sending the bill through WhatsApp...");
    }


}
