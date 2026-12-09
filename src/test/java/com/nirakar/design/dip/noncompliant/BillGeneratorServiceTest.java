package com.nirakar.design.dip.noncompliant;


import org.junit.jupiter.api.Test;

class BillGeneratorServiceTest {

    @Test
    void testGenerateBill_Email() {
        EmailBill emailBill = new EmailBill();
        BillGeneratorService billGeneratorService = new BillGeneratorService();
        billGeneratorService.sendEmail(emailBill);
    }

    @Test
    void testGenerateBill_Pdf() {
        PdfBill pdfBill = new PdfBill();
        BillGeneratorService billGeneratorService = new BillGeneratorService();
        billGeneratorService.printPdfBill(pdfBill);
    }

    @Test
    void testGenerateBill_WhatsApp() {
        WhatsAppBill whatsAppBill = new WhatsAppBill();
        BillGeneratorService billGeneratorService = new BillGeneratorService();
        billGeneratorService.sendWhatsAppBill(whatsAppBill);
    }
}
