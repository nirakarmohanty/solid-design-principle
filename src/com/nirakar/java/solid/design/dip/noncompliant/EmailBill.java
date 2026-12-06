package com.nirakar.java.solid.design.dip.noncompliant;
/**
 * EmailBill class that violates the Dependency Inversion Principle.
 * It is a concrete class that provides the implementation for sending an email.
 */
public class EmailBill {
    public void sendEmail() {
        System.out.println("Sending bill as in email...");
    }
}
