package com.nirakar.design.dip.compliant;

public class DIPMain {
    public static void main(String[] args) {


        BillDelivery pdfBill = new PdfBill();
        BillDelivery emailBill = new EmailBill();
        BillDelivery whatsAppBill = new WhatsAppBill();

        BillGeneratorService billGeneratorService1 = new BillGeneratorService(pdfBill);
        billGeneratorService1.generateBill();

        BillGeneratorService billGeneratorService2 = new BillGeneratorService(emailBill);
        billGeneratorService2.generateBill();

        BillGeneratorService billGeneratorService3 = new BillGeneratorService(whatsAppBill);
        billGeneratorService3.generateBill();


    }
}
