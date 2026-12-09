package com.nirakar.design.ocp;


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
        communicationService.communicate("Email message",CommunicationChannel.EMAIL);
    }

    @Test
    void testSendWhatsApp() {
        communicationService.communicate( "WhatsApp message",CommunicationChannel.WHATSAPP);
    }

    @Test
    void testSendHarCopy() {
        communicationService.communicate("Hard copy",CommunicationChannel.HARDCOPY);
    }
}
