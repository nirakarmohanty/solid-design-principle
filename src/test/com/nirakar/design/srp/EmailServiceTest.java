package test.java.design.srp;

import main.java.design.srp.EmailService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EmailServiceTest {

    @Test
    void testSendOrderConfirmation_ValidEmail() {
        EmailService emailService = new EmailService();
        assertDoesNotThrow(() -> emailService.sendOrderConfirmation("test@example.com"));
    }

    @Test
    void testSendOrderConfirmation_InvalidEmail() {
        EmailService emailService = new EmailService();
        Exception exception = assertThrows(IllegalArgumentException.class, () -> emailService.sendOrderConfirmation(""));
        assertEquals("Invalid email", exception.getMessage());
    }
}
