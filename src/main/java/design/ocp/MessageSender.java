package main.java.design.ocp;

public interface MessageSender {
    String sendMessage(String message,CommunicationChannel channel);
}
