package com.ruburger;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Displays the complete main menu.
 *
 * @author Hiya Savaliya, Monit Shah
 */
public class MainActivity extends AppCompatActivity {

    /**
     * Displays the main menu and connects every button.
     *
     * @param state previously saved screen state
     */
    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);

        findViewById(R.id.burgerButton)
                .setOnClickListener(view -> startActivity(
                        new Intent(this, BurgerActivity.class)));

        findViewById(R.id.sandwichButton)
                .setOnClickListener(view ->
                        FoodActivity.open(
                                this, FoodActivity.SANDWICH));

        findViewById(R.id.beverageButton)
                .setOnClickListener(view ->
                        FoodActivity.open(
                                this, FoodActivity.BEVERAGE));

        findViewById(R.id.sideButton)
                .setOnClickListener(view ->
                        FoodActivity.open(
                                this, FoodActivity.SIDE));

        findViewById(R.id.currentOrderButton)
                .setOnClickListener(view -> startActivity(
                        new Intent(
                                this, CurrentOrderActivity.class)));

        findViewById(R.id.placedOrdersButton)
                .setOnClickListener(view -> startActivity(
                        new Intent(
                                this, PlacedOrdersActivity.class)));
    }
}