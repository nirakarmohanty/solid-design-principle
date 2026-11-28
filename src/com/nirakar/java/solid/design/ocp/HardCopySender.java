package com.nirakar.java.solid.design.ocp;

public class HardCopySender implements MessageSender{
    @Override
    public String sendMessage(String message, CommunicationChannel channel) {
        if (channel != CommunicationChannel.HARDCOPY) {
            throw new IllegalArgumentException("Unsupported communication channel: " + channel);
        }
        return "Sending message via Hard Copy (printout): " + message;
    }
}
