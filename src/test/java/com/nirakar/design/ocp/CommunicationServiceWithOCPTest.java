package com.nirakar.design.ocp;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CommunicationServiceWithOCPTest {

    private CommunicationServiceWithOCP communicationServiceWithOCP;

    @BeforeEach
    void setUp() {
        communicationServiceWithOCP = new CommunicationServiceWithOCP();
    }

    @Test
    void testSendEmail() {
        communicationServiceWithOCP.sendMessage("Email message",new EmailSender(),CommunicationChannel.EMAIL );
    }

    @Test
    void testSendWhatsApp() {
        communicationServiceWithOCP.sendMessage("WhatsApp message",new WhatsAppSender(),CommunicationChannel.WHATSAPP );
    }

    @Test
    void testSendTeams() {
        communicationServiceWithOCP.sendMessage("Teams message",new TeamsSender(), CommunicationChannel.TEAMS);
    }
}

