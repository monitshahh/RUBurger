package com.ruburger.model;

/**
 * Defines sandwich and burger add-ons and their unit charges.
 *
 * @author Hiya Savaliya, Monit Shah
 */
public enum AddOns {

    /** Lettuce costs thirty cents. */
    LETTUCE(0.30),

    /** Tomatoes cost thirty cents. */
    TOMATOES(0.30),

    /** Onions cost thirty cents. */
    ONIONS(0.30),

    /** Avocado costs fifty cents. */
    AVOCADO(0.50),

    /** Cheese costs one dollar. */
    CHEESE(1.00);

    /** Additional charge per item for this add-on. */
    private final double price;

    /**
     * Creates an add-on with its unit charge.
     *
     * @param price additional charge per item
     */
    AddOns(double price) {
        this.price = price;
    }

    /**
     * Returns the additional charge per item.
     *
     * @return add-on unit charge
     */
    public double getPrice() {
        return price;
    }
}