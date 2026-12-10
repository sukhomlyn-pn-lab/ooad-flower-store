package ua.edu.ucu.apps.flowerstore.flower;

/**
 * A single flower: sepal length, colour, price and type.
 * TODO: implement. getColor() returns the hex code ("#FF0000"); setters reject invalid values.
 */
public class Flower {
    private double sepalLength;
    private FlowerColor color;
    private double price;
    private final FlowerType flowerType;

    public Flower() {
        this(FlowerType.ROSE);
    }

    public Flower(FlowerType flowerType) {
        if (flowerType == null) {
            throw new IllegalArgumentException("flowerType must not be null");
        }
        this.flowerType = flowerType;
    }

    /** Copy constructor. */
    public Flower(Flower other) {
        if (other == null) {
            throw new IllegalArgumentException("other must not be null");
        }
        this.sepalLength = other.sepalLength;
        this.color = other.color;
        this.price = other.price;
        this.flowerType = other.flowerType;
    }

    public double getSepalLength() {
        return sepalLength;
    }

    public void setSepalLength(double sepalLength) {
        if (sepalLength < 0 || Double.isNaN(sepalLength)) {
            throw new IllegalArgumentException("sepalLength must not be negative");
        }
        this.sepalLength = sepalLength;
    }

    public String getColor() {
        return color == null ? null : color.toString();
    }

    public void setColor(FlowerColor color) {
        if (color == null) {
            throw new IllegalArgumentException("color must not be null");
        }
        this.color = color;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0 || Double.isNaN(price)) {
            throw new IllegalArgumentException("price must not be negative");
        }
        this.price = price;
    }

    public FlowerType getFlowerType() {
        return flowerType;
    }
}
