package com.ruburger.model;
import java.util.Locale;

/**
 * Represents a sandwich or burger combo with a small side
 * and a medium drink.
 *
 * @author Hiya Savaliya, Monit Shah
 */

public class Combo extends MenuItem {

    /** Additional charge per combo meal. */
    private static final double COMBO_UPCHARGE = 2.00;

    /** Customized sandwich or burger included in the combo. */
    private Sandwich sandwich;

    /** Medium drink included in the combo. */
    private Beverage drink;

    /** Small side included in the combo. */
    private Side side;

    /**
     * Creates a combo with permitted drink and side selections.
     *
     * @param sandwich customized sandwich or burger
     * @param drink medium cola, iced tea, or orange juice
     * @param side small chips or apple slices
     * @throws IllegalArgumentException if a selection is invalid
     */
    public Combo(Sandwich sandwich, Beverage drink, Side side) {
        if (sandwich == null || drink == null || side == null) {
            throw new IllegalArgumentException(
                    "Select a sandwich, drink, and side.");
        }

        if (drink.getSize() != Size.MEDIUM) {
            throw new IllegalArgumentException(
                    "A combo requires a medium drink.");
        }

        Flavor flavor = drink.getFlavor();

        if (flavor != Flavor.COLA
                && flavor != Flavor.ICED_TEA
                && flavor != Flavor.ORANGE_JUICE) {
            throw new IllegalArgumentException(
                    "Select cola, iced tea, or orange juice.");
        }

        if (side.getSize() != Size.SMALL
                || (side.getType() != SideType.CHIPS
                && side.getType() != SideType.APPLE_SLICES)) {
            throw new IllegalArgumentException(
                    "Select small chips or small apple slices.");
        }

        this.sandwich = sandwich;
        this.drink = drink;
        this.side = side;
    }

    /**
     * Returns the sandwich or burger included in the combo.
     *
     * @return customized sandwich or burger
     */
    public Sandwich getSandwich() {
        return sandwich;
    }

    /**
     * Returns the drink included in the combo.
     *
     * @return medium drink
     */
    public Beverage getDrink() {
        return drink;
    }

    /**
     * Returns the side included in the combo.
     *
     * @return small side
     */
    public Side getSide() {
        return side;
    }

    /**
     * Calculates the total price for the combo quantity.
     *
     * @return total combo price
     */
    @Override
    public double price() {
        double sandwichUnitPrice =
                sandwich.price() / sandwich.getQuantity();

        return (sandwichUnitPrice + COMBO_UPCHARGE) * quantity;
    }
    /**
     * Describes the sandwich or burger and included side and drink.
     *
     * @return customized combo description
     */
    public String getDescription() {
        return "Combo: " + sandwich.getDescription()
                + " | Side: " + side.getDescription()
                + " | Drink: " + drink.getDescription();
    }

    /**
     * Returns the combo details, quantity, and total price.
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