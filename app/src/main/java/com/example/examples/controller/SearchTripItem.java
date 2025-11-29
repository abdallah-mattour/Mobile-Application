// SearchTripItem.java
package com.example.examples.controller;

import static com.example.examples.MainActivity.tripItems;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.SearchView;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.examples.R;
import com.example.examples.TripItem;

import java.util.ArrayList;
import java.util.List;

public class SearchTripItem extends AppCompatActivity {

    private Spinner spinner;
    private EditText searchView;
    private Button button;
    private RecyclerView recycler;
    private TripItemAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_search_trip_item);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initViews();
        setupRecyclerView();   // make sure adapter is ready before spinner uses it
        setupSpinner();
        setupSearch();

        if (adapter != null) {
            adapter.updateList(tripItems);
        }
    }

    private void initViews() {
        spinner = findViewById(R.id.spinner);
        searchView = findViewById(R.id.search_view);
        button = findViewById(R.id.button);
        recycler = findViewById(R.id.trip_item_view);
    }

    private void setupSpinner() {
        String[] filterOptions = TripItem.getAllAttributes();

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                filterOptions
        );
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(spinnerAdapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String currentQuery = searchView.getText() != null
                        ? searchView.getText().toString()
                        : "";
                filterTrips(currentQuery);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                if (adapter != null) {
                    adapter.updateList(tripItems);
                }
            }
        });
    }

    private void setupRecyclerView() {
        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setHasFixedSize(true);

        adapter = new TripItemAdapter(
                tripItems,
                trip -> {
                    Intent intent = new Intent(SearchTripItem.this, TripItemDetails.class);
                    intent.putExtra("trip_id", trip.getTripId());
                    startActivity(intent);
                }
        );
        recycler.setAdapter(adapter);
    }

    private void setupSearch() {
        button.setOnClickListener(v -> {
            filterTrips(searchView.getText().toString());
        });

    }

    private void filterTrips(String rawQuery) {
        if (adapter == null) return;

        if (rawQuery == null) {
            rawQuery = "";
        }

        String query = rawQuery.toLowerCase().trim();
//        if (query.isEmpty()) {
//            adapter.updateList(tripItems);
//            return;
//        }

        String selected = "";
        if (spinner.getSelectedItem() != null) {
            selected = spinner.getSelectedItem().toString();
        }

        List<TripItem> filtered = new ArrayList<>();

        for (TripItem t : tripItems) {
            if (t == null) continue;

            switch (selected) {
                case "Trip Name":
                    if (t.getTripName() != null &&
                            t.getTripName().toLowerCase().contains(query)) {
                        filtered.add(t);
                    }
                    break;

                case "Trip Destination":
                    // Assuming TripItem.getTripDescription() is the correct field to search
                    if (t.getTripDescription() != null &&
                            t.getTripDescription().toLowerCase().contains(query)) {
                        filtered.add(t);
                    }
                    break;

                case "Category":
                    if (t.getCategory() != null &&
                            t.getCategory().toString().toLowerCase().contains(query)) {
                        filtered.add(t);
                    }
                    break;

                case "Cost":
                    String costStr = String.valueOf(t.getCost());
                    if (costStr.toLowerCase().contains(query)) {
                        filtered.add(t);
                    }
                    break;

                default:
                    boolean matchesName = t.getTripName() != null &&
                            t.getTripName().toLowerCase().contains(query);
                    boolean matchesDescription = t.getTripDescription() != null &&
                            t.getTripDescription().toLowerCase().contains(query);

                    if (matchesName || matchesDescription) {
                        filtered.add(t);
                    }
                    break;
            }
        }

        adapter.updateList(filtered);
    }
}
