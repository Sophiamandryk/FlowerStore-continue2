package com.example.flowers.model.decorator;

import com.example.flowers.model.Item;

/**
 * Adds ribbon decoration to an item.
 */
public final class RibbonDecorator extends ItemDecorator {

    private static final double RIBBON_COST = 40.0;

    public RibbonDecorator(final Item item) {
        super(item, "ribbon");
    }

    @Override
    public double getPrice() {
        return RIBBON_COST + item.getPrice();
    }
}
