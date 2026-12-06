package com.nirakar.java.solid.design.dip.compliant;
/**
 * WhatsAppBill class that implements the BillGenerator interface.
 * It provides the implementation for generating a bill and sending it through WhatsApp.
 */
public class WhatsAppBill implements BillGenerator{
    @Override
    public void generateBill() {
        System.out.println("Generating bill and sending the bill through WhatsApp...");
    }


}
