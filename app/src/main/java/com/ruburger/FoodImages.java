package com.ruburger;

import com.ruburger.model.Flavor;
import com.ruburger.model.SideType;

/**
 * Maps menu choices to distinct artwork.
 *
 * @author Hiya Savaliya, Monit Shah
 */
public final class FoodImages {

    /** Artwork in the same order as Flavor.values(). */
    private static final int[] DRINKS = {
            R.drawable.drink_cola,
            R.drawable.drink_diet_cola,
            R.drawable.drink_lemon_lime,
            R.drawable.drink_root_beer,
            R.drawable.drink_ginger_ale,
            R.drawable.drink_orange_soda,
            R.drawable.drink_grape_soda,
            R.drawable.drink_lemonade,
            R.drawable.drink_iced_tea,
            R.drawable.drink_green_tea,
            R.drawable.drink_sweet_tea,
            R.drawable.drink_apple_juice,
            R.drawable.drink_orange_juice,
            R.drawable.drink_cranberry_juice,
            R.drawable.drink_water
    };

    /** Prevents construction of this utility class. */
    private FoodImages() { }

    /**
     * Returns the unique artwork for a beverage flavor.
     *
     * @param flavor beverage flavor
     * @return its unique image resource
     */
    public static int drink(Flavor flavor) {
        return DRINKS[flavor.ordinal()];
    }

    /**
     * Returns the artwork for a side type.
     *
     * @param type side type
     * @return side image resource
     */
    public static int side(SideType type) {
        return switch (type) {
            case CHIPS -> R.drawable.side_chips;
            case FRIES -> R.drawable.side_fries;
            case ONION_RINGS -> R.drawable.side_onion_rings;
            case APPLE_SLICES -> R.drawable.side_apple_slices;
        };
    }
}