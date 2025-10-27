package com.example.flowers.api;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.flowers.model.Flower;
import com.example.flowers.service.FlowerService;

/**
 * REST endpoints exposing flower catalog data.
 */
@RestController
@RequestMapping("/api/flowers")
public class FlowerController {

    private final FlowerService flowerService;

    public FlowerController(final FlowerService flowerService) {
        this.flowerService = flowerService;
    }

    @GetMapping
    public List<Flower> listFlowers() {
        return flowerService.getAvailableFlowers();
    }
}
