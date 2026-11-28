package com.nirakar.java.solid.design.lsp.compliant;

public class TataEVCar implements Car , Rechargeable {
    @Override
    public void charge() {
        System.out.println("Tata EV car is charging battery...");
    }

    @Override
    public void start() {
        System.out.println("Tata EV car is starting...");
    }

    @Override
    public void stop() {
        System.out.println("Tata EV car is stopping...");
    }
}
