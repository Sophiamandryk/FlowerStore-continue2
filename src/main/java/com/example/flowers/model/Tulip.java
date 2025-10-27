package com.example.flowers.model;

/**
 * Tulip flower type.
 */
public class Tulip extends Flower {

    public Tulip() {
        super();
        setDescription("Tulip");
    }

    public Tulip(final double sepalLength, final FlowerColor color,
                 final double price) {
        super(sepalLength, color, price, "Tulip");
    }
}
