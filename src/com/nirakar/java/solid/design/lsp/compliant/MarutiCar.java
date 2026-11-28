package com.nirakar.java.solid.design.lsp.compliant;

public class MarutiCar implements FuelPowered,Car {
    @Override
    public void fillFuel() {
        System.out.println("Maruti car is filling fuel...");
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
