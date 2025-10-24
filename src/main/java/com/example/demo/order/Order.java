package com.example.demo.order;

import com.example.demo.delivery.Delivery;
import com.example.demo.payment.Payment;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

public class Order {
    @Getter
    @Setter
    private List<Item> items;
    @Setter
    private Payment paymentStrategy;
    @Setter
    private Delivery deliveryStrategy;

    public double getTotalPrice() {
        return items.stream()
                    .mapToDouble(Item::getTotalPrice)
                    .sum();
    }

    public String processOrder() {
        double price = getTotalPrice();
        String paymentStatus = paymentStrategy.pay(price);
        String deliveryStatus = deliveryStrategy.deliver(items);
        return "Order processed: " + paymentStatus + " | " + deliveryStatus;
    }
}