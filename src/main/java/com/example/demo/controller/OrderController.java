package com.example.demo.controller;

import com.example.demo.delivery.DHLDeliveryStrategy;
import com.example.demo.delivery.PostDeliveryStrategy;
import com.example.demo.order.Item;
import com.example.demo.order.Order;
import com.example.demo.payment.CreditCardPaymentStrategy;
import com.example.demo.payment.PayPalPaymentStrategy;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/order")
public class OrderController {
    @PostMapping("/process")
    public String processOrder(
            @RequestBody List<Item> items,
            @RequestParam String paymentType,
            @RequestParam String deliveryType) {

        Order order = new Order();
        order.setItems(items);

        if ("paypal".equalsIgnoreCase(paymentType)) {
            order.setPaymentStrategy(new PayPalPaymentStrategy("user@example.com"));
        } else {
            order.setPaymentStrategy(new CreditCardPaymentStrategy("1234-5678-9012-3456"));
        }

        if ("dhl".equalsIgnoreCase(deliveryType)) {
            order.setDeliveryStrategy(new DHLDeliveryStrategy());
        } else {
            order.setDeliveryStrategy(new PostDeliveryStrategy());
        }

        return order.processOrder();
    }
}