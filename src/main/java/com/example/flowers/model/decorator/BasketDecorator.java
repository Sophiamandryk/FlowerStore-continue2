package com.example.flowers.model.decorator;

import com.example.flowers.model.Item;

/**
 * Adds a basket to the order.
 */
public final class BasketDecorator extends ItemDecorator {

    private static final double BASKET_COST = 4.0;

    public BasketDecorator(final Item item) {
        super(item, "basket");
    }

    @Override
    public double getPrice() {
        return BASKET_COST + item.getPrice();
    }
}
