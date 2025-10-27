package com.example.flowers.model;

/**
 * Base element for any purchasable item in the flower store domain.
 */
public abstract class Item {

    private String description;

    protected Item() {
        this.description = "";
    }

    protected Item(final String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(final String description) {
        this.description = description;
    }

    /**
     * Returns the price of the item.
     *
     * @return price in monetary units
     */
    public abstract double getPrice();
}
