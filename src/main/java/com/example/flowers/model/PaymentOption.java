package com.example.flowers.model;

/**
 * Lightweight view of a payment strategy exposed via the API.
 *
 * @param code short identifier for the payment option
 * @param name human readable name of the option
 * @param description summary of when to choose this option
 */
public record PaymentOption(String code, String name, String description) {
}
