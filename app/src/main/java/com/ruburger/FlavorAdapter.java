package com.ruburger;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ruburger.model.Flavor;

/**
 * Displays all 15 beverage flavors.
 *
 * @author Hiya Savaliya, Monit Shah
 */
public class FlavorAdapter
        extends RecyclerView.Adapter<FlavorAdapter.Holder> {

    /** Available flavors, in resource-label order. */
    private final Flavor[] flavors = Flavor.values();

    /** Callback for choosing a flavor. */
    private final Selection selection;

    /** Currently selected flavor position. */
    private int selected;

    /** Callback invoked when a flavor is chosen. */
    public interface Selection {

        /**
         * Receives the chosen flavor position.
         *
         * @param position chosen flavor position
         */
        void choose(int position);
    }

    /**
     * Creates the flavor adapter.
     *
     * @param initial selected position
     * @param callback selection callback
     */
    public FlavorAdapter(int initial, Selection callback) {
        selected = initial;
        selection = callback;
    }

    /**
     * Inflates a flavor row.
     *
     * @param parent row parent
     * @param type row type
     * @return new holder
     */
    @NonNull
    @Override
    public Holder onCreateViewHolder(
            @NonNull ViewGroup parent, int type) {
        View row = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.flavor_row, parent, false);

        return new Holder(row);
    }

    /**
     * Displays a flavor image, label, and selection state.
     *
     * @param holder row holder
     * @param position flavor position
     */
    @Override
    public void onBindViewHolder(
            @NonNull Holder holder, int position) {
        String[] names = holder.itemView.getResources()
                .getStringArray(R.array.food_flavors);

        String name = names[position];

        holder.name.setText(name);
        holder.image.setImageResource(
                FoodImages.drink(flavors[position]));
        holder.image.setContentDescription(name);

        holder.itemView.setBackgroundResource(
                position == selected
                        ? R.color.food_selected
                        : android.R.color.transparent);

        holder.itemView.setSelected(position == selected);

        holder.itemView.setContentDescription(
                position == selected
                        ? holder.itemView.getContext().getString(
                        R.string.food_selected_flavor, name)
                        : name);

        holder.itemView.setOnClickListener(view -> {
            int old = selected;
            selected = position;
            notifyItemChanged(old);
            notifyItemChanged(selected);
            selection.choose(position);
        });
    }

    /**
     * Counts the available flavors.
     *
     * @return number of flavors
     */
    @Override
    public int getItemCount() {
        return flavors.length;
    }

    /** Holds the image and name for a flavor row. */
    public static class Holder extends RecyclerView.ViewHolder {

        /** Beverage artwork. */
        private final ImageView image;

        /** Beverage name. */
        private final TextView name;

        /**
         * Connects a flavor row to its controls.
         *
         * @param view inflated row
         */
        public Holder(View view) {
            super(view);
            image = view.findViewById(R.id.flavorImage);
            name = view.findViewById(R.id.flavorName);
        }
    }
}