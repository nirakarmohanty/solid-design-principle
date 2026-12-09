package test.java.design.ocp;

import main.java.design.ocp.CommunicationService;
import main.java.design.ocp.EmailSender;
import main.java.design.ocp.WhatsAppSender;
import main.java.design.ocp.TeamsSender;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CommunicationServiceTest {

    private CommunicationService communicationService;

    @BeforeEach
    void setUp() {
        communicationService = new CommunicationService();
    }

    @Test
    void testSendEmail() {
        communicationService.sendMessage(new EmailSender(), "Email message");
    }

    @Test
    void testSendWhatsApp() {
        communicationService.sendMessage(new WhatsAppSender(), "WhatsApp message");
    }

    @Test
    void testSendTeams() {
        communicationService.sendMessage(new TeamsSender(), "Teams message");
    }
}
