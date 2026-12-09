package com.nirakar.design.dip.noncompliant;

import org.junit.jupiter.api.Test;

class PdfBillTest {

    @Test
    void testDeliverBill() {
        PdfBill pdfBill = new PdfBill();
        pdfBill.printBill();
    }
}
