package com.nirakar.design.dip.noncompliant;


import org.junit.jupiter.api.Test;

class WhatsAppBillTest {

    @Test
    void testDeliverBill() {
        WhatsAppBill whatsAppBill = new WhatsAppBill();
        whatsAppBill.sendBillInWhatsAppMessage();
    }
}
