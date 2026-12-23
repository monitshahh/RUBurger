package com.ruburger;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;

import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import com.ruburger.model.AddOns;
import com.ruburger.model.Bread;
import com.ruburger.model.Burger;
import com.ruburger.model.OrderManager;

/**
 * Customizes burgers and adds them to the current order.
 *
 * @author Hiya Savaliya, Monit Shah
 */
public class BurgerActivity extends AppCompatActivity
        implements AdapterView.OnItemSelectedListener, TextWatcher {

    /** Bread choices in the same order as the displayed labels. */
    private static final Bread[] BREAD_OPTIONS = {
            Bread.BRIOCHE, Bread.WHEAT, Bread.PRETZEL
    };

    /** IDs of the selectable add-on chips. */
    private static final int[] ADDON_IDS = {
            R.id.lettuceChip,
            R.id.tomatoesChip,
            R.id.onionsChip,
            R.id.avocadoChip,
            R.id.cheeseChip
    };

    /** Add-on values corresponding to the chip IDs. */
    private static final AddOns[] ADDON_VALUES = {
            AddOns.LETTUCE,
            AddOns.TOMATOES,
            AddOns.ONIONS,
            AddOns.AVOCADO,
            AddOns.CHEESE
    };

    /** Dropdown containing the available burger breads. */
    private Spinner breadSpinner;

    /** Switch controlling whether the burger has two patties. */
    private SwitchCompat doublePattySwitch;

    /** Group containing the selectable add-ons. */
    private ChipGroup addonChipGroup;

    /** Container displaying quantity validation messages. */
    private TextInputLayout quantityLayout;

    /** Field containing the requested quantity. */
    private TextInputEditText quantityField;

    /** Displays the total price for the selected quantity. */
    private TextView priceText;

    /** Adds the configured burger to the current order. */
    private Button addBurgerButton;

    /**
     * Displays the burger form and connects its controls.
     *
     * @param savedInstanceState saved activity state,
     *                           or null on the first launch
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_burger);

        bindViews();
        setupBreadSpinner();
        setupListeners();
        updatePrice();
    }

    /**
     * Connects the Java fields to their layout controls.
     */
    private void bindViews() {
        breadSpinner = findViewById(R.id.breadSpinner);
        doublePattySwitch = findViewById(R.id.doublePattySwitch);
        addonChipGroup = findViewById(R.id.addonChipGroup);
        quantityLayout = findViewById(R.id.quantityLayout);
        quantityField = findViewById(R.id.quantityField);
        priceText = findViewById(R.id.priceText);
        addBurgerButton = findViewById(R.id.addBurgerButton);
    }

    /**
     * Loads the bread labels into the dropdown.
     */
    private void setupBreadSpinner() {
        ArrayAdapter<CharSequence> adapter =
                ArrayAdapter.createFromResource(
                        this,
                        R.array.burger_bread_options,
                        android.R.layout.simple_spinner_item);

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        breadSpinner.setAdapter(adapter);
        breadSpinner.setOnItemSelectedListener(this);
    }

    /**
     * Connects customization changes and button actions.
     */
    private void setupListeners() {
        doublePattySwitch.setOnCheckedChangeListener(
                (button, checked) -> updatePrice());

        addonChipGroup.setOnCheckedStateChangeListener(
                (group, checkedIds) -> updatePrice());

        quantityField.addTextChangedListener(this);

        addBurgerButton.setOnClickListener(
                view -> addToOrder());

        findViewById(R.id.makeComboButton).setOnClickListener(view -> {
            int count = readQuantity();

            if (count == 0) {
                updatePrice();
                return;
            }

            ComboDialog.show(this, createBurger(count));
        });

        findViewById(R.id.backButton).setOnClickListener(
                view -> finish());
    }

    /**
     * Reads a positive quantity from the input field.
     *
     * @return quantity, or zero when the input is invalid
     */
    private int readQuantity() {
        Editable input = quantityField.getText();

        if (input == null) {
            return 0;
        }

        try {
            int quantity = Integer.parseInt(
                    input.toString().trim());

            return quantity > 0 ? quantity : 0;
        } catch (NumberFormatException exception) {
            return 0;
        }
    }

    /**
     * Builds a burger using the current selections.
     *
     * @param quantity validated number of burgers
     * @return configured burger
     */
    private Burger createBurger(int quantity) {
        int breadIndex = breadSpinner.getSelectedItemPosition();

        Burger burger = new Burger(
                BREAD_OPTIONS[breadIndex],
                doublePattySwitch.isChecked());

        for (int index = 0; index < ADDON_IDS.length; index++) {
            Chip chip = findViewById(ADDON_IDS[index]);

            if (chip.isChecked()) {
                burger.addAddOn(ADDON_VALUES[index]);
            }
        }

        burger.setQuantity(quantity);
        return burger;
    }

    /**
     * Updates the displayed price and quantity validation.
     */
    private void updatePrice() {
        int quantity = readQuantity();

        findViewById(R.id.makeComboButton)
                .setEnabled(quantity > 0);

        if (quantity == 0) {
            quantityLayout.setError(
                    getString(R.string.quantity_error));

            priceText.setText(R.string.price_unavailable);
            addBurgerButton.setEnabled(false);
            return;
        }

        quantityLayout.setError(null);
        addBurgerButton.setEnabled(true);

        Burger burger = createBurger(quantity);

        priceText.setText(
                getString(R.string.item_price, burger.price()));
    }

    /**
     * Adds a valid burger to the shared current order.
     */
    private void addToOrder() {
        int quantity = readQuantity();

        if (quantity == 0) {
            updatePrice();
            return;
        }

        Burger burger = createBurger(quantity);

        OrderManager.getInstance()
                .getCurrentOrder()
                .addItem(burger);

        Toast.makeText(
                this,
                R.string.burger_added,
                Toast.LENGTH_SHORT).show();

        finish();
    }

    /**
     * Refreshes the price when the selected bread changes.
     *
     * @param parent dropdown containing the selection
     * @param view selected item's view
     * @param position selected item's position
     * @param id selected item's row ID
     */
    @Override
    public void onItemSelected(
            AdapterView<?> parent, View view,
            int position, long id) {
        updatePrice();
    }

    /**
     * Handles a dropdown with no selected item.
     *
     * @param parent dropdown whose selection was cleared
     */
    @Override
    public void onNothingSelected(AdapterView<?> parent) {
        // The bread adapter provides a default selection.
    }

    /**
     * Receives notification before quantity text changes.
     *
     * @param text previous text
     * @param start first changed position
     * @param count number of characters being replaced
     * @param after number of replacement characters
     */
    @Override
    public void beforeTextChanged(
            CharSequence text, int start, int count, int after) {
        // Validation occurs after the text changes.
    }

    /**
     * Receives notification while quantity text changes.
     *
     * @param text updated text
     * @param start first changed position
     * @param before number of replaced characters
     * @param count number of inserted characters
     */
    @Override
    public void onTextChanged(
            CharSequence text, int start, int before, int count) {
        // Price updates occur after editing completes.
    }

    /**
     * Refreshes the price after quantity text changes.
     *
     * @param text updated quantity text
     */
    @Override
    public void afterTextChanged(Editable text) {
        updatePrice();
    }
}