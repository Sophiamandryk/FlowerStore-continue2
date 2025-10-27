package com.example.flowers.model.decorator;

import com.example.flowers.model.Item;

/**
 * Base decorator for wrapping items with extra behavior.
 */
public abstract class ItemDecorator extends Item {

    protected final Item item;

    protected ItemDecorator(final Item item, final String description) {
        super(description);
        if (item == null) {
            throw new IllegalArgumentException("item cannot be null");
        }
        this.item = item;
    }

    @Override
    public String getDescription() {
        return item.getDescription() + ", " + super.getDescription();
    }

    @Override
    public abstract double getPrice();
}
