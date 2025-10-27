package com.example.flowers.order.payment;

/**
 * Payment strategy using PayPal account credentials.
 */
public class PayPalPaymentStrategy implements Payment {

    private final String email;

    public PayPalPaymentStrategy(final String email) {
        this.email = email;
    }

    @Override
    public boolean pay(final double price) {
        return price >= 0 && email != null && !email.isBlank();
    }
}
