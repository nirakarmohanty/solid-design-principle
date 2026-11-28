package com.nirakar.java.solid.design.lsp.compliant;

public class HyundaiCar implements Car, FuelPowered {
    @Override
    public void stop() {
        System.out.println("Hyundai car is stopping...");
    };
    @Override
    public  void start() {
        System.out.println("Hyundai car is starting...");
    }

    @Override
    public void fillFuel() {
        System.out.println("Hyundai car is filling fuel...");
    }
}
