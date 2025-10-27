package com.example.flowers.model;

/**
 * Base model for a flower with color, sepal length and price.
 */
public class Flower extends Item {

    private double sepalLength;
    private FlowerColor color;
    private double price;

    public Flower() {
        this(0.0, null, 0.0, "Flower");
    }

    public Flower(final double sepalLength, final FlowerColor color,
                  final double price) {
        this(sepalLength, color, price, buildDescription(color));
    }

    public Flower(final double sepalLength, final FlowerColor color,
                  final double price, final String description) {
        super(description);
        this.sepalLength = sepalLength;
        this.color = color;
        this.price = price;
    }

    private static String buildDescription(final FlowerColor color) {
        return color == null ? "Flower" : color.name().toLowerCase() + " flower";
    }

    public double getSepalLength() {
        return sepalLength;
    }

    public void setSepalLength(final double sepalLength) {
        this.sepalLength = sepalLength;
    }

    public FlowerColor getColor() {
        return color;
    }

    public void setColor(final FlowerColor color) {
        this.color = color;
        if (color != null) {
            setDescription(buildDescription(color));
        }
    }

    public void setPrice(final double price) {
        this.price = price;
    }

    @Override
    public double getPrice() {
        return price;
    }
}
