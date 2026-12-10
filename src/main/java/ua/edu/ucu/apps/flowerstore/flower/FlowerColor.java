package ua.edu.ucu.apps.flowerstore.flower;

/**
 * Flower colours. TODO: store the hex code of each colour (RED is "#FF0000") and return it from
 * toString(). Why is an enum better than a String field with a setter here?
 */
public enum FlowerColor {
    RED("#FF0000"),
    BLUE("#0000FF"),
    WHITE("#FFFFFF"),
    YELLOW("#FFFF00");

    private final String hexCode;

    FlowerColor(String hexCode) {
        this.hexCode = hexCode;
    }

    @Override
    public String toString() {
        return hexCode;
    }
}
