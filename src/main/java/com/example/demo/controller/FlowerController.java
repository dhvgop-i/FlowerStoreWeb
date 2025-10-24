package com.example.demo.controller;

import com.example.demo.flower.Flower;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/flowers")
public class FlowerController {
    @GetMapping("/")
    public List<Flower> getFlowers() {
        return List.of(
            new Flower(1L, 7.5, "Red", 15.99, Flower.FlowerType.ROSE),
            new Flower(2L, 4.2, "White", 5.99, Flower.FlowerType.DAISY),
            new Flower(3L, 5.1, "Yellow", 8.99, Flower.FlowerType.TULIP)
        );
    }
}