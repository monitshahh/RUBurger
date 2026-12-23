package com.ruburger.model;

import java.util.ArrayList;

/**
 * Manages the current order and all placed orders.
 * Provides one shared instance for the application's controllers.
 *
 * @author Hiya Savaliya, Monit Shah
 */
public class OrderManager {

    /** Shared order manager used throughout the application. */
    private static final OrderManager INSTANCE = new OrderManager();

    /** Identification number to assign to the next order. */
    private int nextOrderNumber;

    /** Order currently being prepared. */
    private Order currentOrder;

    /** Orders that have been placed and not canceled. */
    private ArrayList<Order> placedOrders;

    /**
     * Creates the shared manager and its first empty order.
     */
    private OrderManager() {
        nextOrderNumber = 1;
        placedOrders = new ArrayList<>();
        currentOrder = new Order(nextOrderNumber++);
    }

    /**
     * Returns the shared order manager.
     *
     * @return shared manager instance
     */
    public static OrderManager getInstance() {
        return INSTANCE;
    }

    /**
     * Returns the order currently being prepared.
     *
     * @return current order
     */
    public Order getCurrentOrder() {
        return currentOrder;
    }

    /**
     * Returns a copy of the list of placed orders.
     *
     * @return copy of the placed orders
     */
    public ArrayList<Order> getPlacedOrders() {
        return new ArrayList<>(placedOrders);
    }

    /**
     * Places the current order and starts a new empty order.
     *
     * @return order that was placed
     * @throws IllegalStateException if the current order is empty
     */
    public Order placeOrder() {
        if (currentOrder.isEmpty()) {
            throw new IllegalStateException(
                    "Add at least one item before placing the order.");
        }

        Order placedOrder = currentOrder;
        placedOrders.add(placedOrder);
        currentOrder = new Order(nextOrderNumber++);

        return placedOrder;
    }

    /**
     * Finds a placed order using its identification number.
     *
     * @param number order number to find
     * @return matching placed order, or null if not found
     */
    public Order findOrder(int number) {
        for (Order order : placedOrders) {
            if (order.getNumber() == number) {
                return order;
            }
        }

        return null;
    }

    /**
     * Cancels a placed order.
     *
     * @param number identification number of the order to cancel
     * @return true if canceled; false if the order was not found
     */
    public boolean cancelOrder(int number) {
        Order order = findOrder(number);

        if (order == null) {
            return false;
        }

        return placedOrders.remove(order);
    }
}