package com.nirakar.java.solid.design.ocp;

import java.util.Objects;
/*
    * CommunicationService class that handles communication through different channels.
    * This class does not adheres to the Open/Closed Principle (OCP) by allowing
    * new communication channels to be added without modifying existing code.
 */
public class CommunicationService {
    public String communicate(String message, CommunicationChannel channel) {
        Objects.requireNonNull(message, "Message cannot be null");
        Objects.requireNonNull(channel, "Communication channel cannot be null");

        return switch (channel) {
            case WHATSAPP -> "Sending message via WhatsApp communication : " + message;
            case HARDCOPY -> "Sending message via Hard Copy (printout): " + message;
            case EMAIL -> "Sending message via Email (xyz@gmail.com): " + message;
            default -> throw new IllegalArgumentException("Unsupported communication channel: " + channel);
        };
    }
}
