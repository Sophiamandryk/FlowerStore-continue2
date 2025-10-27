package com.example.flowers.model;

/**
 * Rose flower type.
 */
public class Rose extends Flower {

    public Rose() {
        super();
        setDescription("Rose");
    }

    public Rose(final double sepalLength, final FlowerColor color,
                final double price) {
        super(sepalLength, color, price, "Rose");
    }
}
