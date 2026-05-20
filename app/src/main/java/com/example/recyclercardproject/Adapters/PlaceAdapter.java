package com.example.recyclercardproject.Adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.recyclercardproject.Models.PlaceModel;
import com.example.recyclercardproject.R;

import java.util.ArrayList;

public class PlaceAdapter extends RecyclerView.Adapter<PlaceAdapter.viewHolder> {

    ArrayList<PlaceModel> list;
    Context context;

    // Constructor to receive the list from MainActivity
    public PlaceAdapter(ArrayList<PlaceModel> list, Context context) {
        this.list = list;
        this.context = context;
    }

    @NonNull
    @Override
    public viewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflates the single card view design
        View view = LayoutInflater.from(context)
                .inflate(R.layout.sample_recyclerview, parent, false);
        return new viewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull viewHolder holder, int position) {
        // Gets the specific data item for the current row scroll position
        PlaceModel model = list.get(position);

        // Sets the data into the card views dynamically
        holder.placeImage.setImageResource(model.getImage());

        holder.placeName.setText(model.getName());

        holder.placeDescription.setText(model.getDescription());
    }

    @Override
    public int getItemCount() {
        return list.size(); // Controls how many items display in total
    }

    // ViewHolder holds references to the views inside your sample_recyclerview.xml
    public class viewHolder extends RecyclerView.ViewHolder {

        ImageView placeImage;
        TextView placeName, placeDescription;

        public viewHolder(@NonNull View itemView) {
            super(itemView);

            // Connects Java variables to the real layout IDs inside sample_recyclerview.xml
            placeImage = itemView.findViewById(R.id.placeImage);
            placeName = itemView.findViewById(R.id.placeName);

            // Reusing foodName for description placeholder to avoid crashes if layout lacks a second text line
            placeDescription = itemView.findViewById(R.id.placeDescription);
        }
    }
}