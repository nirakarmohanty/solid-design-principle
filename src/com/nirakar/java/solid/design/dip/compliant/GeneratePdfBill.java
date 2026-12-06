package com.nirakar.java.solid.design.dip.compliant;
/**
 * GeneratePdfBill class implements the BillGenerator interface.
 * It provides the functionality to generate a bill in PDF format.
 */
public class GeneratePdfBill implements BillGenerator {
    @Override
    public void generateBill() {
        System.out.println("Generating bill and Printing the PDF bill...");
    }


}
