package com.ruburger.model;

/**
 * Defines side choices and their small-size prices.
 *
 * @author Monit Shah
 */
public enum SideType {

    /** Small chips. */
    CHIPS(1.99),

    /** Small fries. */
    FRIES(2.49),

    /** Small onion rings. */
    ONION_RINGS(3.29),

    /** Small apple slices. */
    APPLE_SLICES(1.29);

    /** Price of a small serving. */
    private final double basePrice;

    /**
     * Creates a side type with its base price.
     *
     * @param basePrice price of a small serving
     */
    SideType(double basePrice) {
        this.basePrice = basePrice;
    }

    /**
     * Returns the price of a small serving.
     *
     * @return small-size price
     */
    public double getBasePrice() {
        return basePrice;
    }
}