package com.example.flowers.order.payment;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentStrategiesTest {

    @Test
    void paypalRequiresValidEmailAndNonNegativePrice() {
        PayPalPaymentStrategy strategy = new PayPalPaymentStrategy("buyer@example.com");

        assertTrue(strategy.pay(0.0));
        assertFalse(strategy.pay(-1.0));

        strategy = new PayPalPaymentStrategy("");
        assertFalse(strategy.pay(10.0));
    }

    @Test
    void creditCardRequiresNumberAndHolderAndNonNegativePrice() {
        CreditCardPaymentStrategy strategy = new CreditCardPaymentStrategy("4111111111111111", "Ada Lovelace");

        assertTrue(strategy.pay(42.5));
        assertFalse(strategy.pay(-10.0));

        strategy = new CreditCardPaymentStrategy("", "Alan Turing");
        assertFalse(strategy.pay(15.0));

        strategy = new CreditCardPaymentStrategy("5555444433332222", "");
        assertFalse(strategy.pay(15.0));
    }
}
