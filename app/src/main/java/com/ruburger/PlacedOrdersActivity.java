package com.ruburger;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.ruburger.model.MenuItem;
import com.ruburger.model.Order;
import com.ruburger.model.OrderManager;

import java.util.ArrayList;

/**
 * Displays placed orders and allows an order to be canceled.
 *
 * @author Hiya Savaliya, Monit Shah
 */
public class PlacedOrdersActivity extends AppCompatActivity
        implements AdapterView.OnItemSelectedListener {

    /** Shared manager containing all customer orders. */
    private final OrderManager orderManager =
            OrderManager.getInstance();

    /** Orders corresponding to the dropdown entries. */
    private final ArrayList<Order> orders = new ArrayList<>();

    /** Items belonging to the currently selected order. */
    private final ArrayList<MenuItem> displayedItems =
            new ArrayList<>();

    /** Dropdown displaying placed order numbers. */
    private Spinner placedOrderSpinner;

    /** Adapter displaying the selected order's items. */
    private ArrayAdapter<MenuItem> itemAdapter;

    /** Displays the selected order's subtotal. */
    private TextView subtotalText;

    /** Displays the selected order's sales tax. */
    private TextView taxText;

    /** Displays the selected order's total. */
    private TextView totalText;

    /** Cancels the selected placed order. */
    private Button cancelOrderButton;

    /**
     * Displays the screen and connects its controls.
     *
     * @param savedInstanceState saved activity state,
     *                           or null on the first launch
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_placed_orders);

        bindViews();
        setupItemList();
        setupListeners();
    }

    /**
     * Reloads placed orders when this screen becomes active.
     */
    @Override
    protected void onResume() {
        super.onResume();
        loadOrders();
    }

    /**
     * Connects Java fields to the layout controls.
     */
    private void bindViews() {
        placedOrderSpinner = findViewById(R.id.placedOrderSpinner);
        subtotalText = findViewById(R.id.placedSubtotalText);
        taxText = findViewById(R.id.placedTaxText);
        totalText = findViewById(R.id.placedTotalText);
        cancelOrderButton =
                findViewById(R.id.cancelPlacedOrderButton);
    }

    /**
     * Creates the item adapter and empty-list message.
     */
    private void setupItemList() {
        ListView itemsList = findViewById(R.id.placedItemsList);

        itemAdapter = new ArrayAdapter<>(
                this,
                R.layout.order_detail_row,
                displayedItems);

        itemsList.setAdapter(itemAdapter);
        itemsList.setEmptyView(
                findViewById(R.id.noPlacedOrdersText));
    }

    /**
     * Connects selection changes and navigation buttons.
     */
    private void setupListeners() {
        placedOrderSpinner.setOnItemSelectedListener(this);

        cancelOrderButton.setOnClickListener(
                view -> confirmCancellation());

        findViewById(R.id.backButton).setOnClickListener(
                view -> finish());
    }

    /**
     * Loads the placed orders and their displayed numbers.
     */
    private void loadOrders() {
        orders.clear();
        orders.addAll(orderManager.getPlacedOrders());

        ArrayList<String> labels = new ArrayList<>();

        for (Order order : orders) {
            labels.add(getString(
                    R.string.order_number_format,
                    order.getNumber()));
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                labels);

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        placedOrderSpinner.setAdapter(adapter);
        placedOrderSpinner.setEnabled(!orders.isEmpty());

        if (!orders.isEmpty()) {
            placedOrderSpinner.setSelection(0);
        }

        displaySelectedOrder();
    }

    /**
     * Returns the order selected in the dropdown.
     *
     * @return selected order, or null when no order is selected
     */
    private Order getSelectedOrder() {
        int position =
                placedOrderSpinner.getSelectedItemPosition();

        if (position < 0 || position >= orders.size()) {
            return null;
        }

        return orders.get(position);
    }

    /**
     * Displays the selected order's items and totals.
     */
    private void displaySelectedOrder() {
        Order order = getSelectedOrder();
        displayedItems.clear();

        double subtotal = 0;
        double salesTax = 0;
        double total = 0;

        if (order != null) {
            displayedItems.addAll(order.getItems());
            subtotal = order.getSubtotal();
            salesTax = order.getSalesTax();
            total = order.getTotal();
        }

        itemAdapter.notifyDataSetChanged();

        subtotalText.setText(getString(
                R.string.order_subtotal_format, subtotal));

        taxText.setText(getString(
                R.string.order_tax_format, salesTax));

        totalText.setText(getString(
                R.string.order_total_format, total));

        cancelOrderButton.setEnabled(order != null);
    }

    /**
     * Requests confirmation before canceling an order.
     */
    private void confirmCancellation() {
        Order order = getSelectedOrder();

        if (order == null) {
            return;
        }

        int number = order.getNumber();

        new AlertDialog.Builder(this)
                .setTitle(R.string.cancel_selected_order)
                .setMessage(getString(
                        R.string.cancel_order_question, number))
                .setNegativeButton(android.R.string.cancel, null)
                .setPositiveButton(android.R.string.ok,
                        (dialog, which) -> cancelOrder(number))
                .show();
    }

    /**
     * Cancels an order and refreshes the displayed orders.
     *
     * @param number identification number of the order to cancel
     */
    private void cancelOrder(int number) {
        if (orderManager.cancelOrder(number)) {
            Toast.makeText(
                    this,
                    getString(R.string.order_cancelled_format,
                            number),
                    Toast.LENGTH_SHORT).show();
        }

        loadOrders();
    }

    /**
     * Displays an order when its number is selected.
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
        displaySelectedOrder();
    }

    /**
     * Clears the display when no order is selected.
     *
     * @param parent dropdown whose selection was cleared
     */
    @Override
    public void onNothingSelected(AdapterView<?> parent) {
        displaySelectedOrder();
    }
}