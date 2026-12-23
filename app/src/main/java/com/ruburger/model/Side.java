package com.ruburger.model;
import java.util.Locale;

/**
 * Represents a side item with a type, serving size, and quantity.
 *
 * @author Hiya Savaliya, Monit Shah
 */
public class Side extends MenuItem {
    /** Additional charge for a medium side. */
    private static final double MEDIUM_UPCHARGE = 0.50;

    /** Additional charge for a large side. */
    private static final double LARGE_UPCHARGE = 1.00;

    /** Type of side ordered. */
    private SideType type;

    /** Serving size selected. */
    private Size size;

    /**
     * Creates a side with the selected type and size.
     *
     * @param type side choice
     * @param size serving size
     * @throws IllegalArgumentException if either selection is null
     */
    public Side(SideType type, Size size) {
        if (type == null || size == null) {
            throw new IllegalArgumentException(
                    "Select a side type and size.");
        }

        this.type = type;
        this.size = size;
    }

    /**
     * Returns the selected side type.
     *
     * @return side type
     */
    public SideType getType() {
        return type;
    }

    /**
     * Returns the selected serving size.
     *
     * @return serving size
     */
    public Size getSize() {
        return size;
    }

    /**
     * Calculates the total price for the selected size and quantity.
     *
     * @return total side price
     */
    @Override
    public double price() {
        double unitPrice = type.getBasePrice();

        if (size == Size.MEDIUM) {
            unitPrice += MEDIUM_UPCHARGE;
        } else if (size == Size.LARGE) {
            unitPrice += LARGE_UPCHARGE;
        }

        return unitPrice * quantity;
    }

    /**
     * Describes the side's size and type.
     *
     * @return side description
     */
    public String getDescription() {
        return size + " "
                + type.name().replace('_', ' ');
    }

    /**
     * Returns the side details, quantity, and total price.
     *
     * @return formatted order-item description
     */
    @Override
    public String toString() {
        return String.format(Locale.US,
                "%d x %s | $%.2f",
                quantity, getDescription(), price());
    }
}
