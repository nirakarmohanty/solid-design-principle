package com.nirakar.java.solid.design.ocp;

public enum CommunicationChannel {
    WHATSAPP("whatsApp"),
    HARDCOPY("hardCopy"),
    EMAIL("email"), TEAMS("teams");

    private final String channelName;

    CommunicationChannel(String channelName) {
        this.channelName = channelName;
    }

    public String getChannelName() {
        return channelName;
    }
}
