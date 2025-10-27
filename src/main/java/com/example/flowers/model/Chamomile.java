package com.example.flowers.model;

/**
 * Chamomile flower type.
 */
public class Chamomile extends Flower {

    public Chamomile() {
        super();
        setDescription("Chamomile");
    }

    public Chamomile(final double sepalLength, final FlowerColor color,
                     final double price) {
        super(sepalLength, color, price, "Chamomile");
    }
}
