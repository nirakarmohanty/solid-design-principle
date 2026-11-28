package com.nirakar.java.solid.design.lsp.noncompliant;

public class MarutiCar extends Car {
    public MarutiCar() {
        System.out.println("MarutiCar object created.");
    }

    @Override
    public void fillFuel() {
        System.out.println("Filling fuel in the Maruti car...");
    }

    @Override
    public void start() {
        System.out.println("Maruti car is starting...");
    }

    @Override
    public void stop() {
        System.out.println("Maruti car is stopping...");
    }
}
