package com.example.flowers.model;

/**
 * Lightweight view of a delivery strategy exposed via the API.
 *
 * @param code short identifier for the delivery option
 * @param name human readable name of the option
 * @param description summary of when to choose this option
 */
public record DeliveryOption(String code, String name, String description) {
}
