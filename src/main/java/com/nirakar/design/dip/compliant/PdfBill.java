package com.nirakar.design.dip.compliant;
/**
 * GeneratePdfBill class implements the BillGenerator interface.
 * It provides the functionality to generate a bill in PDF format.
 */
public class PdfBill implements BillDelivery {
    @Override
    public void deliverBill() {
        System.out.println("Generating bill and Printing the PDF bill...");
    }


}
