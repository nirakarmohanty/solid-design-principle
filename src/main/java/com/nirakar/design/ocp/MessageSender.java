package com.nirakar.design.ocp;

public interface MessageSender {
    String sendMessage(String message,CommunicationChannel channel);
}
