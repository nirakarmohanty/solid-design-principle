lsp package test.java.design.ocp;

import main.java.design.ocp.CommunicationServiceWithOCP;
import main.java.design.ocp.EmailSender;
import main.java.design.ocp.WhatsAppSender;
import main.java.design.ocp.TeamsSender;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CommunicationServiceWithOCPTest {

    private CommunicationServiceWithOCP communicationServiceWithOCP;

    @BeforeEach
    void setUp() {
        communicationServiceWithOCP = new CommunicationServiceWithOCP();
    }
package test.java.design.ocp;
    @Test
    void testSendEmail() {
        communicationServiceWithOCP.sendMessage(new EmailSender(), "Email message");
    }

    @Test
    void testSendWhatsApp() {
        communicationServiceWithOCP.sendMessage(new WhatsAppSender(), "WhatsApp message");
    }

    @Test
    void testSendTeams() {
        communicationServiceWithOCP.sendMessage(new TeamsSender(), "Teams message");
    }
}

import main.java.design.ocp.CommunicationChannel;
import main.java.design.ocp.EmailSender;
import main.java.design.ocp.WhatsAppSender;
import main.java.design.ocp.TeamsSender;
import org.junit.jupiter.api.Test;

class CommunicationChannelTest {

    @Test
    void testEmailSender() {
        CommunicationChannel emailSender = new EmailSender();
        emailSender.send("Email message");
    }

    @Test
    void testWhatsAppSender() {
        CommunicationChannel whatsAppSender = new WhatsAppSender();
        whatsAppSender.send("WhatsApp message");
    }

    @Test
    void testTeamsSender() {
        CommunicationChannel teamsSender = new TeamsSender();
        teamsSender.send("Teams message");
    }
}
