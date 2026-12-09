package test.java.design.dip.compliant;

import main.java.design.dip.compliant.*;
import org.junit.jupiter.api.Test;

class BillDeliveryTest {

    @Test
    void testDeliverBill_Email() {
        BillDelivery emailBill = new EmailBill();
        emailBill.deliverBill("Bill content");
    }

    @Test
    void testDeliverBill_Pdf() {
        BillDelivery pdfBill = new PdfBill();
        pdfBill.deliverBill("Bill content");
    }

    @Test
    void testDeliverBill_WhatsApp() {
        BillDelivery whatsAppBill = new WhatsAppBill();
        whatsAppBill.deliverBill("Bill content");
    }
}
