package com.nirakar.java.solid.design.lsp.noncompliant;

public class MainClass {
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
        car.fillFuel();
        System.out.println("-----------------------------");
    }


}
