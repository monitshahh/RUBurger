package com.ruburger.model;

/**
 * Represents a menu item with an order quantity.
 * Subclasses calculate their total price for that quantity.
 *
 * @author Hiya Savaliya, Monit Shah
 */
public abstract class MenuItem {

    /** Number of units ordered for this menu item. */
    protected int quantity;

    /**
     * Creates a menu item with an initial quantity of one.
     */
    public MenuItem() {
        quantity = 1;
    }

    /**
     * Returns the number of units ordered.
     *
     * @return current order quantity
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Updates the quantity when the supplied value is positive.
     * A nonpositive value leaves the current quantity unchanged.
     *
     * @param quantity proposed number of units to order
     */
    public void setQuantity(int quantity) {
        if (quantity > 0) {
            this.quantity = quantity;
        }
    }

    /**
     * Calculates the total price for this item's quantity.
     *
     * @return total price before sales tax
     */
    public abstract double price();
}