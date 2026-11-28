package com.nirakar.java.solid.design.ocp;

public interface MessageSender {
    String sendMessage(String message,CommunicationChannel channel);
}
