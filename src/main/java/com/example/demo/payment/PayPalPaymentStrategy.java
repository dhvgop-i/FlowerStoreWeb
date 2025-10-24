package com.example.demo.payment;

public class PayPalPaymentStrategy implements Payment {
    private String email;

    public PayPalPaymentStrategy(String email) {
        this.email = email;
    }

    @Override
    public String pay(double amount) {
        System.out.println("Paying $" + amount + " using PayPal (account: " + email + ")");
        return "Paid $" + amount + " with PayPal.";
    }
}