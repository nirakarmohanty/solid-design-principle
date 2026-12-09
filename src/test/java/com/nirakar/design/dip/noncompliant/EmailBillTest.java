package com.nirakar.design.dip.noncompliant;


import org.junit.jupiter.api.Test;

class EmailBillTest {

    @Test
    void testDeliverBill() {
        EmailBill emailBill = new EmailBill();
        emailBill.sendEmail();
    }
}
