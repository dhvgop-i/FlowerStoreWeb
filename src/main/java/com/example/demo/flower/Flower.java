package com.example.demo.flower;

public record Flower(
    Long id,
    double sepalLength,
    String color,
    double price,
    FlowerType type
) 
{
    public enum FlowerType {
        ROSE, TULIP, DAISY
    }
}