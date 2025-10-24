package com.example.demo.payment;

public class CreditCardPaymentStrategy implements Payment {
    private String cardNumber;

    public CreditCardPaymentStrategy(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public String pay(double amount) {
        System.out.println("Paying $" + amount + " with Credit Card " + cardNumber);
        return "Paid $" + amount + " with Credit Card.";
    }
}