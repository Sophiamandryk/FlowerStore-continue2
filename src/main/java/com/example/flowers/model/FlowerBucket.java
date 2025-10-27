package com.example.flowers.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Bucket of flower items that can be priced and searched.
 */
public final class FlowerBucket extends Item {

    private final List<Item> items = new ArrayList<>();

    public FlowerBucket() {
        super("Flower bucket");
    }

    public void addItem(final Item item) {
        if (item != null) {
            items.add(item);
        }
    }

    public List<Item> getItems() {
        return Collections.unmodifiableList(items);
    }

    @Override
    public double getPrice() {
        return items.stream()
            .mapToDouble(Item::getPrice)
            .sum();
    }

    public boolean contains(final Flower pattern) {
        if (pattern == null) {
            return false;
        }
        return items.stream()
            .filter(item -> item instanceof FlowerPack || item instanceof Flower)
            .anyMatch(item -> matches(item, pattern));
    }

    private boolean matches(final Item candidate, final Flower pattern) {
        if (candidate instanceof Flower) {
            return matchesFlower((Flower) candidate, pattern);
        }
        if (candidate instanceof FlowerPack pack) {
            return matchesFlower(pack.getFlower(), pattern);
        }
        return false;
    }

    private boolean matchesFlower(final Flower target, final Flower pattern) {
        if (pattern.getColor() != null && target.getColor() != pattern.getColor()) {
            return false;
        }
        if (pattern.getSepalLength() > 0
            && Double.compare(pattern.getSepalLength(), target.getSepalLength()) != 0) {
            return false;
        }
        if (pattern.getPrice() > 0
            && Double.compare(pattern.getPrice(), target.getPrice()) != 0) {
            return false;
        }
        return true;
    }
}
