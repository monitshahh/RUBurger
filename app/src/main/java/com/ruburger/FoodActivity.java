package com.ruburger;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import com.ruburger.model.AddOns;
import com.ruburger.model.Beverage;
import com.ruburger.model.Bread;
import com.ruburger.model.Flavor;
import com.ruburger.model.MenuItem;
import com.ruburger.model.OrderManager;
import com.ruburger.model.Protein;
import com.ruburger.model.Sandwich;
import com.ruburger.model.Side;
import com.ruburger.model.SideType;
import com.ruburger.model.Size;

import java.util.ArrayList;

/**
 * Configures sandwiches, drinks, and sides.
 *
 * @author Hiya Savaliya, Monit Shah
 */
public class FoodActivity extends AppCompatActivity {

    /** Sandwich form mode. */
    public static final int SANDWICH = 0;

    /** Beverage form mode. */
    public static final int BEVERAGE = 1;

    /** Side form mode. */
    public static final int SIDE = 2;

    /** Number of flavor-grid columns. */
    private static final int COLUMNS = 3;

    /** Intent key for the form mode. */
    private static final String MODE = "food_mode";

    /** Saved first dropdown selection. */
    private static final String PRIMARY = "primary";

    /** Saved second dropdown selection. */
    private static final String SECONDARY = "secondary";

    /** Saved flavor position. */
    private static final String FLAVOR = "flavor";

    /** Saved quantity text. */
    private static final String QUANTITY = "quantity";

    /** Saved selected add-ons. */
    private static final String ADDONS = "addons";

    /** Bread choices in label order. */
    private static final Bread[] BREADS = {
            Bread.BRIOCHE, Bread.WHEAT, Bread.PRETZEL,
            Bread.BAGEL, Bread.SOURDOUGH
    };

    /** Permitted sandwich proteins in label order. */
    private static final Protein[] PROTEINS = {
            Protein.ROAST_BEEF, Protein.SALMON, Protein.CHICKEN
    };

    /** Side choices in label order. */
    private static final SideType[] SIDES = {
            SideType.CHIPS, SideType.FRIES,
            SideType.ONION_RINGS, SideType.APPLE_SLICES
    };

    /** Size choices in label order. */
    private static final Size[] SIZES = {
            Size.SMALL, Size.MEDIUM, Size.LARGE
    };

    /** Current form mode. */
    private int mode;

    /** Current beverage flavor position. */
    private int flavorPosition;

    /** Bread or side selection. */
    private Spinner primary;

    /** Protein or size selection. */
    private Spinner secondary;

    /** Selected add-ons. */
    private ChipGroup addons;

    /** Quantity input. */
    private TextInputEditText quantity;

    /** Quantity validation container. */
    private TextInputLayout quantityLayout;

    /** Total-price label. */
    private TextView price;

    /** Selected food artwork. */
    private ImageView image;

    /** Adds a standalone item. */
    private Button addButton;

    /** Upgrades a sandwich to a combo. */
    private Button comboButton;

    /**
     * Opens the requested food form.
     *
     * @param activity current screen
     * @param mode requested form mode
     */
    public static void open(Activity activity, int mode) {
        Intent intent = new Intent(activity, FoodActivity.class);
        intent.putExtra(MODE, mode);
        activity.startActivity(intent);
    }

    /**
     * Initializes the form and restores customization.
     *
     * @param state previously saved form state
     */
    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_food);

        mode = getIntent().getIntExtra(MODE, SANDWICH);

        bindViews();
        configureMode();
        restoreChoices(state);
        setupFlavors();
        setupListeners();
        refresh();
    }

    /** Connects the form to its layout controls. */
    private void bindViews() {
        primary = findViewById(R.id.foodPrimary);
        secondary = findViewById(R.id.foodSecondary);
        addons = findViewById(R.id.foodAddons);
        quantity = findViewById(R.id.quantityField);
        quantityLayout = findViewById(R.id.quantityLayout);
        price = findViewById(R.id.priceText);
        image = findViewById(R.id.foodImage);
        addButton = findViewById(R.id.addFoodButton);
        comboButton = findViewById(R.id.makeComboButton);
    }

    /** Loads choices and labels for the food category. */
    private void configureMode() {
        TextView title = findViewById(R.id.foodTitle);
        TextView first = findViewById(R.id.foodPrimaryLabel);
        TextView second = findViewById(R.id.foodSecondaryLabel);

        if (mode == SANDWICH) {
            title.setText(R.string.menu_sandwich);
            first.setText(R.string.burger_bread_label);
            second.setText(R.string.food_protein);
            FoodUi.fill(this, primary, R.array.food_breads);
            FoodUi.fill(this, secondary, R.array.food_proteins);
            setupAddons();
        } else {
            title.setText(mode == BEVERAGE
                    ? R.string.menu_beverage : R.string.menu_side);
            first.setText(R.string.food_side_type);
            second.setText(R.string.food_size);
            FoodUi.fill(this, primary, R.array.food_sides);
            FoodUi.fill(this, secondary, R.array.food_sizes);
            addons.setVisibility(View.GONE);
            findViewById(R.id.foodAddonLabel)
                    .setVisibility(View.GONE);
            comboButton.setVisibility(View.GONE);
        }

        if (mode == BEVERAGE) {
            first.setVisibility(View.GONE);
            primary.setVisibility(View.GONE);
        }
    }

    /** Adds one checkable chip for each supported add-on. */
    private void setupAddons() {
        String[] names = getResources()
                .getStringArray(R.array.food_addon_names);

        AddOns[] values = AddOns.values();

        for (int index = 0; index < values.length; index++) {
            Chip chip = new Chip(this);
            chip.setId(View.generateViewId());
            chip.setText(names[index]);
            chip.setCheckable(true);
            chip.setTag(values[index]);
            addons.addView(chip);
        }
    }

    /**
     * Restores customization after screen recreation.
     *
     * @param state saved selections, or null
     */
    private void restoreChoices(Bundle state) {
        if (state == null) {
            return;
        }

        primary.setSelection(state.getInt(PRIMARY));
        secondary.setSelection(state.getInt(SECONDARY));
        flavorPosition = state.getInt(FLAVOR);

        quantity.setText(state.getString(
                QUANTITY, getString(R.string.default_quantity)));

        ArrayList<String> checked =
                state.getStringArrayList(ADDONS);

        for (int index = 0; index < addons.getChildCount(); index++) {
            Chip chip = (Chip) addons.getChildAt(index);

            chip.setChecked(checked != null
                    && checked.contains(
                    ((AddOns) chip.getTag()).name()));
        }
    }

    /** Configures the image-based flavor grid for beverages. */
    private void setupFlavors() {
        RecyclerView flavors = findViewById(R.id.flavorList);

        if (mode != BEVERAGE) {
            flavors.setVisibility(View.GONE);
            findViewById(R.id.foodFlavorLabel)
                    .setVisibility(View.GONE);
            return;
        }

        flavors.setLayoutManager(
                new GridLayoutManager(this, COLUMNS));

        flavors.setNestedScrollingEnabled(false);

        flavors.setAdapter(new FlavorAdapter(
                flavorPosition, position -> {
            flavorPosition = position;
            refresh();
        }));
    }

    /** Connects price updates, order addition, and upgrades. */
    private void setupListeners() {
        FoodUi.listen(primary, this::refresh);
        FoodUi.listen(secondary, this::refresh);
        FoodUi.watch(quantity, this::refresh);

        addons.setOnCheckedStateChangeListener(
                (group, ids) -> refresh());

        addButton.setOnClickListener(view -> addItem());

        comboButton.setOnClickListener(view -> {
            int count = FoodUi.quantity(quantity);

            if (count > 0 && mode == SANDWICH) {
                ComboDialog.show(
                        this, (Sandwich) build(count));
            }
        });

        findViewById(R.id.backButton)
                .setOnClickListener(view -> finish());
    }

    /**
     * Builds an item with the chosen quantity.
     *
     * @param count positive quantity
     * @return customized menu item
     */
    private MenuItem build(int count) {
        MenuItem item;
        int first = primary.getSelectedItemPosition();
        int second = secondary.getSelectedItemPosition();

        if (mode == SANDWICH) {
            Sandwich sandwich =
                    new Sandwich(BREADS[first], PROTEINS[second]);

            for (int index = 0;
                 index < addons.getChildCount(); index++) {
                Chip chip = (Chip) addons.getChildAt(index);

                if (chip.isChecked()) {
                    sandwich.addAddOn((AddOns) chip.getTag());
                }
            }

            item = sandwich;
        } else if (mode == BEVERAGE) {
            item = new Beverage(
                    SIZES[second], Flavor.values()[flavorPosition]);
        } else {
            item = new Side(SIDES[first], SIZES[second]);
        }

        item.setQuantity(count);
        return item;
    }

    /** Validates quantity and refreshes the calculated price. */
    private void refresh() {
        int count = FoodUi.quantity(quantity);
        boolean valid = count > 0;

        quantityLayout.setError(
                valid ? null : getString(R.string.quantity_error));

        addButton.setEnabled(valid);
        comboButton.setEnabled(valid);

        price.setText(valid
                ? getString(R.string.item_price, build(count).price())
                : getString(R.string.price_unavailable));

        updateImage();
    }

    /** Updates artwork and its accessible description. */
    private void updateImage() {
        if (mode == SANDWICH) {
            image.setImageResource(R.drawable.food_sandwich);
            image.setContentDescription(
                    getString(R.string.menu_sandwich));
        } else if (mode == BEVERAGE) {
            image.setImageResource(FoodImages.drink(
                    Flavor.values()[flavorPosition]));

            image.setContentDescription(getResources()
                    .getStringArray(
                            R.array.food_flavors)[flavorPosition]);
        } else {
            image.setImageResource(FoodImages.side(
                    SIDES[primary.getSelectedItemPosition()]));

            image.setContentDescription(
                    primary.getSelectedItem().toString());
        }
    }

    /** Adds a standalone item without creating a combo. */
    private void addItem() {
        int count = FoodUi.quantity(quantity);

        if (count == 0) {
            refresh();
            return;
        }

        OrderManager.getInstance()
                .getCurrentOrder()
                .addItem(build(count));

        Toast.makeText(this, R.string.food_added,
                Toast.LENGTH_SHORT).show();

        finish();
    }

    /**
     * Saves customization for screen recreation.
     *
     * @param state destination for saved customization
     */
    @Override
    protected void onSaveInstanceState(Bundle state) {
        super.onSaveInstanceState(state);

        state.putInt(PRIMARY, primary.getSelectedItemPosition());
        state.putInt(SECONDARY, secondary.getSelectedItemPosition());
        state.putInt(FLAVOR, flavorPosition);
        state.putString(QUANTITY, quantity.getText().toString());

        ArrayList<String> checked = new ArrayList<>();

        for (int index = 0; index < addons.getChildCount(); index++) {
            Chip chip = (Chip) addons.getChildAt(index);

            if (chip.isChecked()) {
                checked.add(((AddOns) chip.getTag()).name());
            }
        }

        state.putStringArrayList(ADDONS, checked);
    }
}