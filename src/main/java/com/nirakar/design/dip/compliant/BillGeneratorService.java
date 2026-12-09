package com.nirakar.design.dip.compliant;

/**
 * BillGeneratorService class that depends on the BillGenerator interface.
 * It can work with any implementation of the BillGenerator interface.
 */
public class BillGeneratorService {

    private BillDelivery billGenerator;

    public BillGeneratorService(BillDelivery billGenerator) {
            this.billGenerator = billGenerator;
    }

    public void generateBill() {
        billGenerator.deliverBill(); // Email Bill or PDF Bill or WhatsApp Bill
    }

}
