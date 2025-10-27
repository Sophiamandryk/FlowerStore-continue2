package com.example.flowers.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.flowers.model.Chamomile;
import com.example.flowers.model.Flower;
import com.example.flowers.model.FlowerColor;
import com.example.flowers.model.Rose;
import com.example.flowers.model.Tulip;

/**
 * Provides access to the catalog of flowers available in the store.
 */
@Service
public class FlowerService {

    public List<Flower> getAvailableFlowers() {
        return List.of(
            new Rose(35, FlowerColor.RED, 55),
            new Tulip(25, FlowerColor.YELLOW, 30),
            new Chamomile(15, FlowerColor.WHITE, 20)
        );
    }
}
