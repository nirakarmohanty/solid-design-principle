package com.nirakar.design.lsp.noncompliant;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CarTest {

    @Test
    void testHyundaiCar() {
        main.java.design.lsp.noncompliant.HyundaiCar car = new main.java.design.lsp.noncompliant.HyundaiCar();
        assertDoesNotThrow(car::fillFuel);
    }

    @Test
    void testTataEVCar() {
        main.java.design.lsp.noncompliant.TataEVCar car = new main.java.design.lsp.noncompliant.TataEVCar();
        assertDoesNotThrow(car::start);
        assertDoesNotThrow(car::start);
        assertThrows(UnsupportedOperationException.class, car::fillFuel);
    }

    @Test
    void testMarutiCar() {
        main.java.design.lsp.noncompliant.MarutiCar car = new main.java.design.lsp.noncompliant.MarutiCar();
        assertDoesNotThrow(car::fillFuel);
        assertDoesNotThrow(car::start);
        assertDoesNotThrow(car::stop);
    }
}
