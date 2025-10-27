package com.example.flowers.order.delivery;

import java.util.List;

import com.example.flowers.model.Item;

/**
 * Strategy interface for delivering items.
 */
public interface Delivery {

    boolean deliver(List<Item> items);
}
