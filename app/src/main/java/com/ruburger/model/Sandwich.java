package com.ruburger.model;

import java.util.ArrayList;
import java.util.Locale;

/**
 * Represents a sandwich customized with bread, protein, and add-ons.
 *
 * @author Hiya Savaliya, Monit Shah
 */
public class Sandwich extends MenuItem {

    /** Base price of a roast beef sandwich. */
    private static final double ROAST_BEEF_PRICE = 10.99;

    /** Base price of a chicken sandwich. */
    private static final double CHICKEN_PRICE = 8.99;

    /** Base price of a salmon sandwich. */
    private static final double SALMON_PRICE = 9.99;

    /** Selected bread. */
    protected Bread bread;

    /** Selected protein. */
    protected Protein protein;

    /** Selected add-ons without duplicates. */
    protected ArrayList<AddOns> addOns;

    /**
     * Creates a sandwich with the selected bread and protein.
     *
     * @param bread selected bread
     * @param protein selected protein
     */
    public Sandwich(Bread bread, Protein protein) {
        this.bread = bread;
        this.protein = protein;
        addOns = new ArrayList<>();
    }

    /**
     * Adds a nonnull add-on if it has not already been selected.
     *
     * @param addOn add-on to select
     */
    public void addAddOn(AddOns addOn) {
        if (addOn != null && !addOns.contains(addOn)) {
            addOns.add(addOn);
        }
    }

    /**
     * Removes the specified add-on if it is selected.
     *
     * @param addOn add-on to remove
     */
    public void removeAddOn(AddOns addOn) {
        addOns.remove(addOn);
    }

    /**
     * Calculates the customized sandwich price for its quantity.
     *
     * @return total sandwich price before sales tax
     * @throws IllegalArgumentException if the protein is not a sandwich option
     */
    @Override
    public double price() {
        double unitPrice = switch (protein) {
            case ROAST_BEEF -> ROAST_BEEF_PRICE;
            case CHICKEN -> CHICKEN_PRICE;
            case SALMON -> SALMON_PRICE;
            default -> throw new IllegalArgumentException(
                    "Invalid sandwich protein");
        };

        for (AddOns addOn : addOns) {
            unitPrice += addOn.getPrice();
        }

        return unitPrice * quantity;
    }

    /**
     * Describes the sandwich's protein, bread, and add-ons.
     *
     * @return customized sandwich description
     */
    public String getDescription() {
        String extras = addOns.isEmpty() ? "None" : addOns.toString();

        return protein + " sandwich"
                + " | Bread: " + bread
                + " | Add-ons: " + extras;
    }

    /**
     * Returns the sandwich details, quantity, and total price.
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