package com.example.examples.controller;

import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.examples.R;
import com.example.examples.TripItem;

import java.util.ArrayList;
import java.util.List;

public class TripItemAdapter extends RecyclerView.Adapter<TripItemAdapter.ViewHolder> {

    private List<TripItem> tripItems;
    private final OnTripClickListener listener;

    public TripItemAdapter(List<TripItem> initialItems, OnTripClickListener listener) {
        // make a COPY so we don't touch MainActivity.tripItems
        this.tripItems = new ArrayList<>(initialItems);
        this.listener = listener;
    }

    public void updateList(List<TripItem> newItems) {
        this.tripItems.clear();
        this.tripItems.addAll(newItems);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TripItemAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.activity_trip_item_adapter, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TripItemAdapter.ViewHolder holder, int position) {
        TripItem trip = tripItems.get(position);

        android.util.Log.d(
                "DEBUG_TRIP",
                "Binding position " + position + " | name=" + trip.getTripName()
                        + " | image=" + trip.getTripImage()
        );

        holder.tripName.setText(trip.getTripName());
        holder.tripDestination.setText(trip.getTripDestination());

        if (trip.getCategory() != null) {
            holder.category.setText(trip.getCategory().toString());
        } else {
            holder.category.setText("");
        }

        if (trip.getCost() != null) {
            holder.cost.setText(String.valueOf(trip.getCost()));
        } else {
            holder.cost.setText("");
        }

        if (trip.getRequiresReservation() != null) {
            holder.requiresReservation.setText(
                    trip.getRequiresReservation() ? "Reservation required" : "No reservation"
            );
        } else {
            holder.requiresReservation.setText("");
        }

        Glide.with(holder.itemView.getContext())
                .load(Uri.parse(trip.getTripImage()))
                .into(holder.image);

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), TripItemDetails.class);
            intent.putExtra("trip_id", trip.getTripId());
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return tripItems != null ? tripItems.size() : 0;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView tripName;
        TextView tripDestination;
        TextView category;
        TextView cost;
        TextView requiresReservation;

        public ViewHolder(View itemView) {
            super(itemView);

            image = itemView.findViewById(R.id.trip_Image);
            tripName = itemView.findViewById(R.id.trip_name);
            tripDestination = itemView.findViewById(R.id.trip_destination);
            category = itemView.findViewById(R.id.category_spinner);
            cost = itemView.findViewById(R.id.trip_cost);
            requiresReservation = itemView.findViewById(R.id.requires_reservation);

            itemView.setOnClickListener(v -> {
                if (listener == null) return;
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION) {
                    TripItem clickedTrip = tripItems.get(position);
                    listener.onTripClick(clickedTrip);
                }
            });
        }
    }

    public interface OnTripClickListener {
        void onTripClick(TripItem trip);
    }
}
