package com.nirakar.java.solid.design.dip.noncompliant;


/**
 * BillGeneratorService class that violates the Dependency Inversion Principle.
 * It depends on concrete classes (GeneratePdfBill and EmailBill) instead of abstractions.
 */
public class BillGeneratorService {

    private PdfBill printBill;

    private EmailBill emailService;

    private  WhatsAppBill whatsAppService;

    public void printPdfBill(PdfBill printBill) {
        this.printBill = printBill;
        printBill.printBill();
    }

    public void sendEmail(EmailBill emailService) {
        this.emailService = emailService;
        emailService.sendEmail();
    }

    public void sendWhatsAppBill(WhatsAppBill whatsAppService) {
        this.whatsAppService = whatsAppService;
        whatsAppService.sendBillInWhatsAppMessage();
    }

}
