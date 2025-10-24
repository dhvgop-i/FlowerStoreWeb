package com.example.demo.delivery;

import com.example.demo.order.Item;
import java.util.List;

public class DHLDeliveryStrategy implements Delivery {
    @Override
    public String deliver(List<Item> items) {
        System.out.println("Shipping " + items.size() + " items via DHL Express.");
        return "Delivered via DHL.";
    }
}