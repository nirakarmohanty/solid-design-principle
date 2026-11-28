package com.nirakar.java.solid.design.ocp;

public class TeamsSender implements MessageSender {
    @Override
    public String sendMessage(String message, CommunicationChannel channel) {
        return "Teams message sent via " + channel.getChannelName() + ": " + message;
    }
}
