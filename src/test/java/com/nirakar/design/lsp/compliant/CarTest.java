package com.nirakar.design.lsp.compliant;

import org.junit.jupiter.api.Test;

class CarTest {

    @Test
    void testFuelPoweredCar() {
        FuelPowered car = new MarutiCar();
        car.fillFuel();
    }

    @Test
    void testRechargeableCar() {
        Rechargeable car = new TataEVCar();
        car.charge();
    }

    @Test
    void testHyundaiCar() {
        FuelPowered car = new HyundaiCar();
        car.fillFuel();
    }
}
