package com.nirakar.java.solid.design.lsp.noncompliant;

public class TataEVCar extends Car {
    public TataEVCar() {
        System.out.println("TataEVCar object created.");
    }

    @Override
    public void start() {
        System.out.println("Tata EV car is starting silently...");
    }

    @Override
    public void stop() {
        System.out.println("Tata EV car is stopping silently...");
    }

    // Overriding fillFuel method to indicate that this car does not use fuel
    @Override
    public void fillFuel() {
        throw new UnsupportedOperationException("Tata EV car does not use fuel.");
    }
}
