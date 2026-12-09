package test.java.design.lsp.noncompliant;

import main.java.design.lsp.noncompliant.*;
import org.junit.jupiter.api.Test;

class CarTest {

    @Test
    void testHyundaiCar() {
        HyundaiCar car = new HyundaiCar();
        car.refuel();
    }

    @Test
    void testTataEVCar() {
        TataEVCar car = new TataEVCar();
        car.recharge();
    }

    @Test
    void testMarutiCar() {
        MarutiCar car = new MarutiCar();
        car.refuel();
    }
}
