package com.example.flowers.order.delivery;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.example.flowers.model.Flower;
import com.example.flowers.model.FlowerColor;
import com.example.flowers.model.Item;

class DeliveryStrategiesTest {

    private static List<Item> sampleItems() {
        return List.<Item>of(new Flower(10.0, FlowerColor.WHITE, 5.0));
    }

    @Test
    void dhlDeliveryRequiresItems() {
        DHLDeliveryStrategy strategy = new DHLDeliveryStrategy();

        assertTrue(strategy.deliver(sampleItems()));
        assertFalse(strategy.deliver(List.of()));
        assertFalse(strategy.deliver(null));
    }

    @Test
    void postDeliveryRequiresItems() {
        PostDeliveryStrategy strategy = new PostDeliveryStrategy();

        assertTrue(strategy.deliver(sampleItems()));
        assertFalse(strategy.deliver(List.of()));
        assertFalse(strategy.deliver(null));
    }
}
