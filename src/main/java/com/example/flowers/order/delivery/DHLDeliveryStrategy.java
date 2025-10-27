package com.example.flowers.order.delivery;

import java.util.List;

import com.example.flowers.model.Item;

/**
 * Delivery strategy using DHL courier services.
 */
public class DHLDeliveryStrategy implements Delivery {

    @Override
    public boolean deliver(final List<Item> items) {
        return items != null && !items.isEmpty();
    }
}
