package com.ruburger.model;

/**
 * Represents a customized single- or double-patty beef burger.
 *
 * @author Hiya Savaliya, Monit Shah
 */
public class Burger extends Sandwich {

    /** Base price of a single-patty burger. */
    private static final double SINGLE_PATTY_PRICE = 6.99;

    /** Additional charge for a second beef patty. */
    private static final double DOUBLE_PATTY_UPCHARGE = 2.50;

    /** Whether the burger includes two beef patties. */
    private boolean doublePatty;

    /**
     * Creates a burger with the selected bread and patty count.
     *
     * @param bread selected bread
     * @param doublePatty true for two patties; false for one
     */
    public Burger(Bread bread, boolean doublePatty) {
        super(bread, Protein.BEEF_PATTY);
        this.doublePatty = doublePatty;
    }

    /**
     * Determines whether the burger has two patties.
     *
     * @return true for a double-patty burger
     */
    public boolean isDoublePatty() {
        return doublePatty;
    }

    /**
     * Updates the patty selection.
     *
     * @param doublePatty true for two patties; false for one
     */
    public void setDoublePatty(boolean doublePatty) {
        this.doublePatty = doublePatty;
    }

    /**
     * Calculates the customized burger price for its quantity.
     *
     * @return total burger price before sales tax
     */
    @Override
    public double price() {
        double unitPrice = SINGLE_PATTY_PRICE;

        if (doublePatty) {
            unitPrice += DOUBLE_PATTY_UPCHARGE;
        }

        for (AddOns addOn : addOns) {
            unitPrice += addOn.getPrice();
        }

        return unitPrice * quantity;
    }

    /**
     * Describes the burger's patty selection, bread, and add-ons.
     *
     * @return customized burger description
     */
    @Override
    public String getDescription() {
        String patty = doublePatty
                ? "Double-patty burger" : "Single-patty burger";

        String extras = addOns.isEmpty() ? "None" : addOns.toString();

        return patty
                + " | Bread: " + bread
                + " | Add-ons: " + extras;
    }
}