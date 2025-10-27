package com.example.flowers.order;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.example.flowers.model.Flower;
import com.example.flowers.model.FlowerColor;
import com.example.flowers.model.Rose;
import com.example.flowers.model.decorator.PaperDecorator;
import com.example.flowers.order.delivery.DHLDeliveryStrategy;
import com.example.flowers.order.delivery.PostDeliveryStrategy;
import com.example.flowers.order.payment.CreditCardPaymentStrategy;
import com.example.flowers.order.payment.PayPalPaymentStrategy;

class OrderTest {

    @Test
    void calculatesTotalPriceWithDecorators() {
        Flower rose = new Rose(30, FlowerColor.RED, 50);
        PaperDecorator wrapped = new PaperDecorator(rose);

        Order order = new Order();
        assertTrue(order.addItem(wrapped));
        assertEquals(63.0, order.calculateTotalPrice(), 0.0001);
    }

    @Test
    void processesOrderWithDifferentStrategies() {
        Order order = new Order();
        order.addItem(new Flower(25, FlowerColor.YELLOW, 30));

        order.setPaymentStrategy(new PayPalPaymentStrategy("customer@example.com"));
        order.setDeliveryStrategy(new DHLDeliveryStrategy());

        assertTrue(order.processOrder());

        order.setPaymentStrategy(new CreditCardPaymentStrategy("", "John"));
        assertFalse(order.processOrder());
    }

    @Test
    void requiresStrategiesBeforeProcessing() {
        Order order = new Order();
        order.addItem(new Flower(10, FlowerColor.WHITE, 15));

        assertThrows(IllegalStateException.class, order::processOrder);

        order.setPaymentStrategy(new PayPalPaymentStrategy("buyer@example.com"));
        assertThrows(IllegalStateException.class, order::processOrder);

        order.setDeliveryStrategy(new PostDeliveryStrategy());
        assertTrue(order.processOrder());
    }
}
