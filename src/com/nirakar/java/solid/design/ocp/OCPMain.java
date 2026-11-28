package com.nirakar.java.solid.design.ocp;

public class OCPMain {
    public static void main(String[] args) {
       /* CommunicationService communicationService = new CommunicationService();

        String message = "Hello, this is a test message.";

        // Communicate via WhatsApp
        String whatsappResponse = communicationService.communicate(message, CommunicationChannel.WHATSAPP);
        System.out.println(whatsappResponse);

        // Communicate via Hard Copy
        String hardCopyResponse = communicationService.communicate(message, CommunicationChannel.HARDCOPY);
        System.out.println(hardCopyResponse);

        // Communicate via Email
        String emailResponse = communicationService.communicate(message, CommunicationChannel.EMAIL);
        System.out.println(emailResponse);

        */
        String message = "Hello, this is a test message.";
        CommunicationServiceWithOCP communicationServiceWithOCP = new CommunicationServiceWithOCP();
        System.out.println( communicationServiceWithOCP.sendMessage(message, new WhatsAppSender(), CommunicationChannel.WHATSAPP));
        System.out.println(communicationServiceWithOCP.sendMessage(message, new EmailSender(), CommunicationChannel.EMAIL));
        System.out.println(communicationServiceWithOCP.sendMessage(message, new HardCopySender(), CommunicationChannel.HARDCOPY));
        // New communication channel added without modifying existing code
        System.out.println(communicationServiceWithOCP.sendMessage(message, new TeamsSender(), CommunicationChannel.TEAMS));
    }
}
