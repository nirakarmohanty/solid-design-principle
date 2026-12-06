package com.nirakar.java.solid.design.dip.compliant;

/**
 * BillGeneratorService class that depends on the BillGenerator interface.
 * It can work with any implementation of the BillGenerator interface.
 */
public class BillGeneratorService {

    private BillGenerator billGenerator;

    public BillGeneratorService(BillGenerator billGenerator) {
            this.billGenerator = billGenerator;
    }

    public void generateBill() {
        billGenerator.generateBill();
    }

}
