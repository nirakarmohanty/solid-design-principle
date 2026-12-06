package com.nirakar.java.solid.design.dip.noncompliant;
/**
 * GeneratePdfBill class that violates the Dependency Inversion Principle.
 * It is a concrete class that provides the implementation for generating a PDF bill.
 */
public class PdfBill {

    public void printBill() {
        System.out.println("Printing bill from PDF ...");
    }
}
