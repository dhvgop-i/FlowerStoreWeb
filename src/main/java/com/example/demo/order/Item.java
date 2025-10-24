package com.example.demo.order;

public record Item(
    String name,
    int quantity,
    double price
) 
{
    public double getTotalPrice() {
        return quantity * price;
    }
}