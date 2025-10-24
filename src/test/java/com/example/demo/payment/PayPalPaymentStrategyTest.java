package com.example.demo.payment;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PayPalPaymentStrategyTest {

    @Test
    void testPay() {
        Payment payment = new PayPalPaymentStrategy("test@user.com");
        String status = payment.pay(75.25);
        assertNotNull(status);
        assertTrue(status.contains("Paid $75.25"));
        assertTrue(status.contains("PayPal"));
    }
}