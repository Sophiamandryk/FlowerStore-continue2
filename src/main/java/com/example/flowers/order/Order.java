package com.example.flowers.order;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

import com.example.flowers.model.Item;
import com.example.flowers.order.delivery.Delivery;
import com.example.flowers.order.payment.Payment;

/**
 * Represents a client's order of flower shop items.
 */
public class Order {

    private final List<Item> items = new LinkedList<>();
    private Payment paymentStrategy;
    private Delivery deliveryStrategy;

    public void setPaymentStrategy(final Payment paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void setDeliveryStrategy(final Delivery deliveryStrategy) {
        this.deliveryStrategy = deliveryStrategy;
    }

    public boolean addItem(final Item item) {
        if (item == null) {
            return false;
        }
        return items.add(item);
    }

    public boolean removeItem(final Item item) {
        return items.remove(item);
    }

    public List<Item> getItems() {
        return Collections.unmodifiableList(items);
    }

    public double calculateTotalPrice() {
        return items.stream()
            .mapToDouble(Item::getPrice)
            .sum();
    }

    public boolean processOrder() {
        if (paymentStrategy == null || deliveryStrategy == null) {
            throw new IllegalStateException("Payment and delivery strategies must be set");
        }
        final double total = calculateTotalPrice();
        if (!paymentStrategy.pay(total)) {
            return false;
        }
        return deliveryStrategy.deliver(List.copyOf(items));
    }
}
