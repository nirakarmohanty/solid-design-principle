package com.nirakar.java.solid.design.lsp.noncompliant;

public class HyundaiCar extends Car {
    public HyundaiCar() {
        System.out.println("HyundaiCar object created.");
    }

    @Override
    public void fillFuel() {
        System.out.println("Filling fuel in the Hyundai car...");
    }

    @Override
    public void start() {
        System.out.println("Hyundai car is starting...");
    }

    @Override
    public void stop() {
        System.out.println("Hyundai car is stopping...");
    }
}
