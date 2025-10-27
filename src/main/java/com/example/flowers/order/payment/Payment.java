package com.example.flowers.order.payment;

/**
 * Strategy interface for processing payments.
 */
public interface Payment {

    boolean pay(double price);
}
