package com.example.flowers.model.decorator;

import com.example.flowers.model.Item;

/**
 * Adds paper wrapping to an item.
 */
public final class PaperDecorator extends ItemDecorator {

    private static final double PAPER_COST = 13.0;

    public PaperDecorator(final Item item) {
        super(item, "paper wrap");
    }

    @Override
    public double getPrice() {
        return PAPER_COST + item.getPrice();
    }
}
