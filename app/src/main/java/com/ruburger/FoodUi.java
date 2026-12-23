package com.ruburger;

import android.app.Activity;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import com.google.android.material.textfield.TextInputEditText;

/**
 * Shared form listeners and validation.
 *
 * @author Hiya Savaliya, Monit Shah
 */
public final class FoodUi {

    /** Prevents construction of this utility class. */
    private FoodUi() { }

    /**
     * Loads resource labels into a dropdown.
     *
     * @param activity screen context
     * @param spinner dropdown
     * @param array string-array resource
     */
    public static void fill(
            Activity activity, Spinner spinner, int array) {
        ArrayAdapter<CharSequence> adapter =
                ArrayAdapter.createFromResource(
                        activity, array,
                        android.R.layout.simple_spinner_item);

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        spinner.setAdapter(adapter);
    }

    /**
     * Registers a dropdown selection callback.
     *
     * @param spinner dropdown
     * @param action selection callback
     */
    public static void listen(Spinner spinner, Runnable action) {
        spinner.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {

                    /**
                     * Runs the dropdown selection callback.
                     *
                     * @param parent dropdown
                     * @param view selected row
                     * @param position selected position
                     * @param id row ID
                     */
                    @Override
                    public void onItemSelected(
                            AdapterView<?> parent, View view,
                            int position, long id) {
                        action.run();
                    }

                    /**
                     * Handles an empty dropdown.
                     *
                     * @param parent dropdown without a selection
                     */
                    @Override
                    public void onNothingSelected(
                            AdapterView<?> parent) { }
                });
    }

    /**
     * Reads a positive quantity without throwing on invalid input.
     *
     * @param field quantity input
     * @return positive quantity, or zero
     */
    public static int quantity(TextInputEditText field) {
        if (field.getText() == null) {
            return 0;
        }

        try {
            int number = Integer.parseInt(
                    field.getText().toString().trim());

            return number > 0 ? number : 0;
        } catch (NumberFormatException exception) {
            return 0;
        }
    }

    /**
     * Registers a callback after quantity edits.
     *
     * @param field input
     * @param action callback after editing
     */
    public static void watch(
            TextInputEditText field, Runnable action) {
        field.addTextChangedListener(new TextWatcher() {

            /**
             * Receives the text before an edit.
             *
             * @param text old text
             * @param start first changed position
             * @param count removed characters
             * @param after inserted characters
             */
            @Override
            public void beforeTextChanged(
                    CharSequence text, int start,
                    int count, int after) { }

            /**
             * Receives text during an edit.
             *
             * @param text updated text
             * @param start first changed position
             * @param before removed characters
             * @param count inserted characters
             */
            @Override
            public void onTextChanged(
                    CharSequence text, int start,
                    int before, int count) { }

            /**
             * Runs the callback after an edit.
             *
             * @param value edited text
             */
            @Override
            public void afterTextChanged(Editable value) {
                action.run();
            }
        });
    }
}