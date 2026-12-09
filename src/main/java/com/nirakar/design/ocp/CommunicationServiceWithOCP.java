package com.nirakar.design.ocp;

public class CommunicationServiceWithOCP {

    public String sendMessage(String message, MessageSender sender, CommunicationChannel channel) {
        return sender.sendMessage(message, channel);
    }
}
