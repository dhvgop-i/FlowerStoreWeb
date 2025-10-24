package com.example.demo.delivery;

import com.example.demo.order.Item;
import java.util.List;

public class PostDeliveryStrategy implements Delivery {
    @Override
    public String deliver(List<Item> items) {
        System.out.println("Shipping " + items.size() + " items via Post Office.");
        return "Delivered via Post Office.";
    }
}