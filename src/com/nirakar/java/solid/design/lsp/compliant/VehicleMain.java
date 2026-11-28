package com.nirakar.java.solid.design.lsp.compliant;


public class VehicleMain {
    public static void main(String[] args) {
        serviceCar(new HyundaiCar());
        serviceCar(new MarutiCar());
        serviceCar(new TataEVCar());
    }
    public static void serviceCar(Car car){
        System.out.println("-----------------------------");
        System.out.println("Type of car: " + car.getClass().getSimpleName());
        car.start();
        car.stop();
        if (car instanceof FuelPowered) {
            ((FuelPowered) car).fillFuel();
        } else if (car instanceof Rechargeable) {
            ((Rechargeable) car).charge();
        }
        System.out.println("-----------------------------");
    }
}
