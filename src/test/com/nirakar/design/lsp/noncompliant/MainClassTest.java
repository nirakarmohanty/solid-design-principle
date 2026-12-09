package test.java.design.lsp.noncompliant;

import main.java.design.lsp.noncompliant.*;
import org.junit.jupiter.api.Test;
package test.java.design.lsp.compliant;
class MainClassTest {

    @Test
    void testMainClass() {
        MainClass.main(new String[]{});
    }
}

import main.java.design.lsp.compliant.*;
import org.junit.jupiter.api.Test;

class CarTest {

    @Test
    void testFuelPoweredCar() {
        FuelPowered car = new MarutiCar();
        car.refuel();
    }

    @Test
    void testRechargeableCar() {
        Rechargeable car = new TataEVCar();
        car.recharge();
    }

    @Test
    void testHyundaiCar() {
        FuelPowered car = new HyundaiCar();
        car.refuel();
    }
}
