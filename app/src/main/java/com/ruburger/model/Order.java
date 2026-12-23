package com.ruburger.model;

import java.util.ArrayList;

/**
 * Represents a customer order containing menu items.
 *
 * @author Hiya Savaliya, Monit Shah
 */
public class Order {

    /** New Jersey sales tax rate. */
    private static final double SALES_TAX_RATE = 0.06625;

    /** Conversion factor used for rounding to cents. */
    private static final double CENTS_PER_DOLLAR = 100.0;

    /** Unique identification number of this order. */
    private int number;

    /** Menu items included in this order. */
    private ArrayList<MenuItem> items;

    /**
     * Creates an empty order with the specified number.
     *
     * @param number positive order identification number
     * @throws IllegalArgumentException if the number is not positive
     */
    public Order(int number) {
        if (number <= 0) {
            throw new IllegalArgumentException(
                    "Order number must be positive.");
        }

        this.number = number;
        items = new ArrayList<>();
    }

    /**
     * Returns this order's identification number.
     *
     * @return order number
     */
    public int getNumber() {
        return number;
    }

    /**
     * Returns a copy of this order's item list.
     *
     * @return copy of the ordered items
     */
    public ArrayList<MenuItem> getItems() {
        return new ArrayList<>(items);
    }

    /**
     * Adds a menu item to this order.
     *
     * @param item menu item to add
     * @throws IllegalArgumentException if the item is null
     */
    public void addItem(MenuItem item) {
        if (item == null) {
            throw new IllegalArgumentException(
                    "Select an item to add.");
        }

        items.add(item);
    }

    /**
     * Removes the first occurrence of a menu item.
     *
     * @param item menu item to remove
     * @return true if an item was removed; false otherwise
     */
    public boolean removeItem(MenuItem item) {
        return items.remove(item);
    }

    /**
     * Removes all items from this order.
     */
    public void clear() {
        items.clear();
    }

    /**
     * Determines whether this order contains no items.
     *
     * @return true if the order is empty; false otherwise
     */
    public boolean isEmpty() {
        return items.isEmpty();
    }

    /**
     * Calculates the order amount before sales tax.
     *
     * @return subtotal rounded to cents
     */
    public double getSubtotal() {
        double subtotal = 0;

        for (MenuItem item : items) {
            subtotal += item.price();
        }

        return roundToCents(subtotal);
    }

    /**
     * Calculates sales tax on the order subtotal.
     *
     * @return sales tax rounded to cents
     */
    public double getSalesTax() {
        return roundToCents(getSubtotal() * SALES_TAX_RATE);
    }

    /**
     * Calculates the subtotal plus sales tax.
     *
     * @return order total rounded to cents
     */
    public double getTotal() {
        return roundToCents(getSubtotal() + getSalesTax());
    }

    /**
     * Rounds an amount to the nearest cent.
     *
     * @param amount monetary amount to round
     * @return amount rounded to cents
     */
    private double roundToCents(double amount) {
        return Math.round(amount * CENTS_PER_DOLLAR)
                / CENTS_PER_DOLLAR;
    }
}