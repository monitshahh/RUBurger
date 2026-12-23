package com.ruburger;

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;

import com.ruburger.model.Beverage;
import com.ruburger.model.Combo;
import com.ruburger.model.Flavor;
import com.ruburger.model.OrderManager;
import com.ruburger.model.Sandwich;
import com.ruburger.model.Side;
import com.ruburger.model.SideType;
import com.ruburger.model.Size;

/**
 * Upgrades a customized meal to a combo.
 *
 * @author Hiya Savaliya, Monit Shah
 */
public final class ComboDialog {

    /** Permitted medium drinks, in dropdown order. */
    private static final Flavor[] DRINKS = {
            Flavor.COLA, Flavor.ICED_TEA, Flavor.ORANGE_JUICE
    };

    /** Permitted small sides, in dropdown order. */
    private static final SideType[] SIDES = {
            SideType.CHIPS, SideType.APPLE_SLICES
    };

    /** Screen opening this dialog. */
    private final Activity activity;

    /** Customized burger or sandwich, including quantity. */
    private final Sandwich base;

    /** Dialog content. */
    private final View content;

    /** Selected medium drink. */
    private final Spinner drink;

    /** Selected small side. */
    private final Spinner side;

    /**
     * Creates a dialog for the customized meal.
     *
     * @param owner screen
     * @param meal customized burger or sandwich
     */
    private ComboDialog(Activity owner, Sandwich meal) {
        activity = owner;
        base = meal;

        content = owner.getLayoutInflater().inflate(
                R.layout.dialog_combo, null);

        drink = content.findViewById(R.id.comboDrinkSpinner);
        side = content.findViewById(R.id.comboSideSpinner);
    }

    /**
     * Opens the combo upgrade dialog.
     *
     * @param activity current screen
     * @param base customized meal
     */
    public static void show(Activity activity, Sandwich base) {
        new ComboDialog(activity, base).open();
    }

    /** Displays permitted choices and confirmation buttons. */
    private void open() {
        FoodUi.fill(activity, drink, R.array.food_combo_drinks);
        FoodUi.fill(activity, side, R.array.food_combo_sides);

        TextView details = content.findViewById(R.id.comboBaseText);
        details.setText(activity.getString(
                R.string.food_combo_base,
                base.getQuantity(), base.getDescription()));

        FoodUi.listen(drink, this::refresh);
        FoodUi.listen(side, this::refresh);
        refresh();

        new AlertDialog.Builder(activity)
                .setTitle(R.string.food_make_combo)
                .setView(content)
                .setNegativeButton(android.R.string.cancel, null)
                .setPositiveButton(R.string.add_to_order,
                        (dialog, which) -> {
                            OrderManager.getInstance()
                                    .getCurrentOrder()
                                    .addItem(build());

                            Toast.makeText(activity,
                                    R.string.food_added,
                                    Toast.LENGTH_SHORT).show();

                            activity.finish();
                        })
                .show();
    }

    /**
     * Builds the combo with the original meal quantity.
     *
     * @return combo with one side and drink per meal
     */
    private Combo build() {
        Beverage beverage = new Beverage(
                Size.MEDIUM,
                DRINKS[drink.getSelectedItemPosition()]);

        Side selectedSide = new Side(
                SIDES[side.getSelectedItemPosition()], Size.SMALL);

        Combo combo = new Combo(base, beverage, selectedSide);
        combo.setQuantity(base.getQuantity());

        return combo;
    }

    /** Refreshes the total and selection-specific artwork. */
    private void refresh() {
        Combo combo = build();

        TextView price = content.findViewById(R.id.comboPriceText);
        price.setText(activity.getString(
                R.string.item_price, combo.price()));

        ImageView drinkImage =
                content.findViewById(R.id.comboDrinkImage);
        ImageView sideImage =
                content.findViewById(R.id.comboSideImage);

        drinkImage.setImageResource(
                FoodImages.drink(combo.getDrink().getFlavor()));

        sideImage.setImageResource(
                FoodImages.side(combo.getSide().getType()));

        drinkImage.setContentDescription(
                drink.getSelectedItem().toString());

        sideImage.setContentDescription(
                side.getSelectedItem().toString());
    }
}