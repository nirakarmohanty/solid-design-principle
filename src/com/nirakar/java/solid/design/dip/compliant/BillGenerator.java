package com.nirakar.java.solid.design.dip.compliant;
/**
 * BillGenerator interface defines the contract for generating bills.
 * It allows different implementations for generating bills in various formats or through different channels.
 */
public interface BillGenerator {

    public void generateBill() ;
}
