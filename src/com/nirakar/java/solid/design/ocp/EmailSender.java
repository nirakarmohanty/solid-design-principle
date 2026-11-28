package com.nirakar.java.solid.design.ocp;

public class EmailSender implements MessageSender{
    @Override
    public String sendMessage(String message, CommunicationChannel channel) {
        if (channel != CommunicationChannel.EMAIL) {
            throw new IllegalArgumentException("Unsupported communication channel: " + channel);
        }
        return "Sending message via Email communication : " + message;
    }
}
