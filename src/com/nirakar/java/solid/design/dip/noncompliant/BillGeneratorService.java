package com.nirakar.java.solid.design.dip.noncompliant;




/**
 * BillGeneratorService class that violates the Dependency Inversion Principle.
 * It depends on concrete classes (GeneratePdfBill and EmailBill) instead of abstractions.
 */
public class BillGeneratorService {

    private GeneratePdfBill printBill;

    private EmailBill emailService;

    public void printPdfBill(GeneratePdfBill printBill) {
        this.printBill = printBill;
        printBill.printBill();
    }

    public void sendEmail(EmailBill emailService) {
        this.emailService = emailService;
        emailService.sendEmail();
    }


}
