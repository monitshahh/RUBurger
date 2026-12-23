package com.ruburger.model;

import java.util.Locale;

/**
 * Represents a beverage with a selected flavor, size, and quantity.
 *
 * @author Hiya Savaliya, Monit Shah
 */
public class Beverage extends MenuItem {

    /** Price of one small beverage. */
    private static final double SMALL_PRICE = 1.99;

    /** Price of one medium beverage. */
    private static final double MEDIUM_PRICE = 2.49;

    /** Price of one large beverage. */
    private static final double LARGE_PRICE = 2.99;

    /** Selected serving size. */
    private Size size;

    /** Selected beverage flavor. */
    private Flavor flavor;

    /**
     * Creates a beverage with the selected size and flavor.
     *
     * @param size selected serving size
     * @param flavor selected beverage flavor
     */
    public Beverage(Size size, Flavor flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    /**
     * Returns the selected serving size.
     *
     * @return beverage size
     */
    public Size getSize() {
        return size;
    }

    /**
     * Returns the selected flavor.
     *
     * @return beverage flavor
     */
    public Flavor getFlavor() {
        return flavor;
    }

    /**
     * Calculates the beverage price for its size and quantity.
     *
     * @return total beverage price before sales tax
     */
    @Override
    public double price() {
        double unitPrice = switch (size) {
            case SMALL -> SMALL_PRICE;
            case MEDIUM -> MEDIUM_PRICE;
            case LARGE -> LARGE_PRICE;
        };

        return unitPrice * quantity;
    }

    /**
     * Describes the drink's size and flavor.
     *
     * @return beverage description
     */
    public String getDescription() {
        return size + " "
                + flavor.name().replace('_', ' ')
                + " drink";
    }

    /**
     * Returns the beverage details, quantity, and total price.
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