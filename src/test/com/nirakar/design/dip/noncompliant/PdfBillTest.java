package test.java.design.dip.noncompliant;

import main.java.design.dip.noncompliant.PdfBill;
import org.junit.jupiter.api.Test;

class PdfBillTest {

    @Test
    void testDeliverBill() {
        PdfBill pdfBill = new PdfBill();
        pdfBill.deliverBill("Bill content");
    }
}
