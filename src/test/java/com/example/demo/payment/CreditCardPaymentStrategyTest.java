package com.example.demo.payment;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CreditCardPaymentStrategyTest {

    @Test
    void testPay() {
        Payment payment = new CreditCardPaymentStrategy("1234-5678");
        String status = payment.pay(100.50);
        assertNotNull(status);
        assertTrue(status.contains("Paid $100.5"));
        assertTrue(status.contains("Credit Card"));
    }
}