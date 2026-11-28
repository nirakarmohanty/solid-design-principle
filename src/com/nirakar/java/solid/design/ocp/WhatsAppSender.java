package com.nirakar.java.solid.design.ocp;

public class WhatsAppSender implements MessageSender{
    @Override
    public String sendMessage(String message, CommunicationChannel channel) {
        if (channel != CommunicationChannel.WHATSAPP) {
            throw new IllegalArgumentException("Unsupported communication channel: " + channel);
        }
        return "Sending message via WhatsApp communication : " + message;
    }
}
