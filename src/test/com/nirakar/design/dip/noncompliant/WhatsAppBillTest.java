package test.java.design.dip.noncompliant;

import main.java.design.dip.noncompliant.WhatsAppBill;
import org.junit.jupiter.api.Test;
package test.java.design.dip.compliant;
class WhatsAppBillTest {

    @Test
    void testDeliverBill() {
        WhatsAppBill whatsAppBill = new WhatsAppBill();
        whatsAppBill.deliverBill("Bill content");
    }
}

import main.java.design.dip.compliant.*;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;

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
