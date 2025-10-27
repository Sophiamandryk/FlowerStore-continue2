package com.example.flowers.order.payment;

/**
 * Payment via credit card details.
 */
public class CreditCardPaymentStrategy implements Payment {

    private final String cardNumber;
    private final String cardHolder;

    public CreditCardPaymentStrategy(final String cardNumber,
                                     final String cardHolder) {
        this.cardNumber = cardNumber;
        this.cardHolder = cardHolder;
    }

    @Override
    public boolean pay(final double price) {
        return price >= 0 && cardNumber != null && !cardNumber.isBlank()
            && cardHolder != null && !cardHolder.isBlank();
    }
}
