package com.ruburger;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.ruburger.model.MenuItem;
import com.ruburger.model.Order;
import com.ruburger.model.OrderManager;

import java.util.ArrayList;

/**
 * Displays, edits, and places the current customer order.
 *
 * @author Hiya Savaliya, Monit Shah
 */
public class CurrentOrderActivity extends AppCompatActivity {

    /** Shared manager containing current and placed orders. */
    private final OrderManager orderManager =
            OrderManager.getInstance();

    /** Items currently displayed in the list. */
    private final ArrayList<MenuItem> displayedItems =
            new ArrayList<>();

    /** Adapter displaying the menu items. */
    private ArrayAdapter<MenuItem> itemAdapter;

    /** Selectable list of ordered items. */
    private ListView orderItemsList;

    /** Displays the current order number. */
    private TextView orderNumberText;

    /** Displays the subtotal before tax. */
    private TextView subtotalText;

    /** Displays the calculated sales tax. */
    private TextView taxText;

    /** Displays the total including tax. */
    private TextView totalText;

    /** Removes the selected item. */
    private Button removeItemButton;

    /** Clears all current order items. */
    private Button clearOrderButton;

    /** Places the current order. */
    private Button placeOrderButton;

    /**
     * Creates the order screen and connects its controls.
     *
     * @param savedInstanceState saved activity state,
     *                           or null on the first launch
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_current_order);

        bindViews();
        setupItemList();
        setupListeners();
    }

    /**
     * Refreshes the order whenever this screen becomes active.
     */
    @Override
    protected void onResume() {
        super.onResume();
        refreshOrder();
    }

    /**
     * Connects Java fields to the layout controls.
     */
    private void bindViews() {
        orderItemsList = findViewById(R.id.orderItemsList);
        orderNumberText = findViewById(R.id.orderNumberText);
        subtotalText = findViewById(R.id.subtotalText);
        taxText = findViewById(R.id.taxText);
        totalText = findViewById(R.id.totalText);
        removeItemButton = findViewById(R.id.removeItemButton);
        clearOrderButton = findViewById(R.id.clearOrderButton);
        placeOrderButton = findViewById(R.id.placeOrderButton);
    }

    /**
     * Creates the item adapter and empty-list message.
     */
    private void setupItemList() {
        itemAdapter = new ArrayAdapter<>(
                this,
                R.layout.order_item_row,
                displayedItems);

        orderItemsList.setAdapter(itemAdapter);
        orderItemsList.setChoiceMode(ListView.CHOICE_MODE_SINGLE);
        orderItemsList.setEmptyView(
                findViewById(R.id.emptyOrderText));
    }

    /**
     * Connects the order action buttons.
     */
    private void setupListeners() {
        removeItemButton.setOnClickListener(
                view -> removeSelectedItem());

        clearOrderButton.setOnClickListener(
                view -> confirmClearOrder());

        placeOrderButton.setOnClickListener(
                view -> confirmPlaceOrder());

        findViewById(R.id.backButton).setOnClickListener(
                view -> finish());
    }

    /**
     * Reloads the current order and updates all totals.
     */
    private void refreshOrder() {
        Order order = orderManager.getCurrentOrder();

        displayedItems.clear();
        displayedItems.addAll(order.getItems());

        orderItemsList.clearChoices();
        itemAdapter.notifyDataSetChanged();

        orderNumberText.setText(getString(
                R.string.order_number_format, order.getNumber()));

        subtotalText.setText(getString(
                R.string.order_subtotal_format, order.getSubtotal()));

        taxText.setText(getString(
                R.string.order_tax_format, order.getSalesTax()));

        totalText.setText(getString(
                R.string.order_total_format, order.getTotal()));

        boolean hasItems = !order.isEmpty();
        removeItemButton.setEnabled(hasItems);
        clearOrderButton.setEnabled(hasItems);
        placeOrderButton.setEnabled(hasItems);
    }

    /**
     * Removes the selected item from the current order.
     */
    private void removeSelectedItem() {
        int position = orderItemsList.getCheckedItemPosition();

        if (position < 0 || position >= displayedItems.size()) {
            Toast.makeText(
                    this,
                    R.string.select_item_to_remove,
                    Toast.LENGTH_SHORT).show();
            return;
        }

        MenuItem item = displayedItems.get(position);
        orderManager.getCurrentOrder().removeItem(item);
        refreshOrder();
    }

    /**
     * Requests confirmation before clearing the current order.
     */
    private void confirmClearOrder() {
        if (orderManager.getCurrentOrder().isEmpty()) {
            return;
        }

        new AlertDialog.Builder(this)
                .setTitle(R.string.clear_current_order)
                .setMessage(R.string.clear_order_question)
                .setNegativeButton(android.R.string.cancel, null)
                .setPositiveButton(android.R.string.ok,
                        (dialog, which) -> {
                            orderManager.getCurrentOrder().clear();
                            refreshOrder();
                        })
                .show();
    }

    /**
     * Requests confirmation before placing the current order.
     */
    private void confirmPlaceOrder() {
        Order order = orderManager.getCurrentOrder();

        if (order.isEmpty()) {
            return;
        }

        String message = getString(
                R.string.place_order_question,
                order.getNumber(),
                order.getTotal());

        new AlertDialog.Builder(this)
                .setTitle(R.string.place_order)
                .setMessage(message)
                .setNegativeButton(android.R.string.cancel, null)
                .setPositiveButton(R.string.place_order,
                        (dialog, which) -> placeCurrentOrder())
                .show();
    }

    /**
     * Saves the current order and displays the next empty order.
     */
    private void placeCurrentOrder() {
        if (orderManager.getCurrentOrder().isEmpty()) {
            return;
        }

        Order placedOrder = orderManager.placeOrder();

        Toast.makeText(
                this,
                getString(R.string.order_placed_format,
                        placedOrder.getNumber()),
                Toast.LENGTH_SHORT).show();

        refreshOrder();
    }
}