package test.java.design.dip.noncompliant;

import main.java.design.dip.noncompliant.*;
import org.junit.jupiter.api.Test;

class BillGeneratorServiceTest {

    @Test
    void testGenerateBill_Email() {
        BillGeneratorService billGeneratorService = new BillGeneratorService();
        billGeneratorService.generateBill("Bill content", "email");
    }

    @Test
    void testGenerateBill_Pdf() {
        BillGeneratorService billGeneratorService = new BillGeneratorService();
        billGeneratorService.generateBill("Bill content", "pdf");
    }

    @Test
    void testGenerateBill_WhatsApp() {
        BillGeneratorService billGeneratorService = new BillGeneratorService();
        billGeneratorService.generateBill("Bill content", "whatsapp");
    }
}
