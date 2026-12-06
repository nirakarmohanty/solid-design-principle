package com.nirakar.java.solid.design.dip.compliant;
/**
 * EmailBill class that implements the BillGenerator interface.
 * It provides the implementation for generating a bill and sending it through email.
 */
public class EmailBill implements BillGenerator {

    @Override
    public void generateBill() {
        System.out.println("Generating bill and sending through email...");
    }
}
