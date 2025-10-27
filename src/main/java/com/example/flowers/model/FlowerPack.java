package com.example.flowers.model;

/**
 * Pack of identical flowers.
 */
public final class FlowerPack extends Item {

    private final Flower flower;
    private final int amount;

    public FlowerPack(final Flower flower, final int amount) {
        super(amount + " x " + (flower != null ? flower.getDescription() : "unknown"));
        if (flower == null) {
            throw new IllegalArgumentException("flower cannot be null");
        }
        if (amount < 0) {
            throw new IllegalArgumentException("amount cannot be negative");
        }
        this.flower = flower;
        this.amount = amount;
    }

    public Flower getFlower() {
        return flower;
    }

    public int getAmount() {
        return amount;
    }

    @Override
    public double getPrice() {
        return flower.getPrice() * amount;
    }
}
