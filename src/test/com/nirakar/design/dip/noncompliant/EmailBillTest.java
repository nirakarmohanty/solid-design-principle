package test.java.design.dip.noncompliant;

import main.java.design.dip.noncompliant.EmailBill;
import org.junit.jupiter.api.Test;

class EmailBillTest {

    @Test
    void testDeliverBill() {
        EmailBill emailBill = new EmailBill();
        emailBill.deliverBill("Bill content");
    }
}
