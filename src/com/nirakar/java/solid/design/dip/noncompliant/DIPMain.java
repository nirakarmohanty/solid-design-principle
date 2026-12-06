package com.nirakar.java.solid.design.dip.noncompliant;

public class DIPMain {
    public static void main(String[] args) {
        GeneratePdfBill generatePdfBill = new GeneratePdfBill();
        EmailBill emailBill = new EmailBill();

        BillGeneratorService billGeneratorService1 = new BillGeneratorService();
        billGeneratorService1.printPdfBill(generatePdfBill);
        billGeneratorService1.sendEmail(emailBill);



    }
}
