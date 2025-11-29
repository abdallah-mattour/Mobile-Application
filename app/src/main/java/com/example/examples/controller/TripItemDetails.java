package com.example.examples.controller;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.example.examples.Category;
import com.example.examples.R;
import com.example.examples.TripItem;

import java.time.LocalDate;
import java.util.Calendar;
import java.util.Locale;

import static com.example.examples.MainActivity.tripItems;

public class TripItemDetails extends AppCompatActivity {

    private ImageView tripImage;
    private TextView tripName;
    private TextView tripDestination;
    private Spinner category;
    private EditText date;
    private TextView cost;
    private Switch requiresReservation;
    private EditText tripDescription;
    private Button edit;
    private Button done;
    private Button delete;

    private TripItem selectedTrip = null;
    private boolean isEditing = false;

    private static final String[] CATEGORIES =
            {"Transport", "Stay", "Food", "Activity", "Shopping", "Tour"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_trip_item_details);

        initViews();
        initCategorySpinner();

        int tripId = getIntent().getIntExtra("trip_id", -1);
        selectedTrip = findTripById(tripId);

        if (selectedTrip == null) {
            finish();
            return;
        }


        bindTripFromModel(selectedTrip);


        if (savedInstanceState != null) {
            restoreFromState(savedInstanceState);
        } else {
            isEditing = false;
        }

        applyEditingState(isEditing);
        setupListeners();
    }

    private void setupListeners() {
        date.setOnClickListener(v -> showDatePicker());

        edit.setOnClickListener(v -> {
            isEditing = true;
            applyEditingState(true);
        });

        done.setOnClickListener(v -> {
            if (!validateInput()) {
                return;
            }


            selectedTrip.setTripName(tripName.getText().toString());
            selectedTrip.setTripDestination(tripDestination.getText().toString());
            selectedTrip.setTripDescription(tripDescription.getText().toString());
            selectedTrip.setCost(Double.parseDouble(cost.getText().toString()));
            selectedTrip.setCategory(Category.valueOf(category.getSelectedItem().toString()));
            selectedTrip.setDate(LocalDate.parse(date.getText().toString()));
            selectedTrip.setRequiresReservation(requiresReservation.isChecked());

            isEditing = false;
            applyEditingState(false);


            Intent result = new Intent();
            result.putExtra("deleted_id", selectedTrip.getTripId());
            setResult(RESULT_OK, result);
            finish();
        });

        delete.setOnClickListener(v -> {
            tripItems.remove(selectedTrip);
            Intent result = new Intent();
            setResult(RESULT_OK, result);
            finish();
        });
    }

    private void showDatePicker() {
        final Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog dialog = new DatePickerDialog(
                TripItemDetails.this,
                (view, selectedYear, selectedMonth, selectedDay) -> {
                    String formatted = selectedYear + "-" +
                            String.format("%02d", (selectedMonth + 1)) + "-" +
                            String.format("%02d", selectedDay);
                    date.setText(formatted);
                },
                year, month, day
        );

        dialog.show();
    }

    private boolean validateInput() {
        String nameText = tripName.getText().toString().trim();
        String destinationText = tripDestination.getText().toString().trim();
        String costText = cost.getText().toString().trim();
        String descriptionText = tripDescription.getText().toString().trim();

        if (nameText.isEmpty() || destinationText.isEmpty() ||
                costText.isEmpty() || descriptionText.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return false;
        }

        try {
            double parsedCost = Double.parseDouble(costText);
            if (parsedCost < 0) {
                Toast.makeText(this, "Please enter a valid trip cost", Toast.LENGTH_SHORT).show();
                return false;
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter a valid trip cost", Toast.LENGTH_SHORT).show();
            return false;
        }

        return true;
    }

    private TripItem findTripById(int tripId) {
        if (tripId == -1) return null;
        for (TripItem t : tripItems) {
            if (t.getTripId() == tripId) {
                return t;
            }
        }
        return null;
    }

    private void bindTripFromModel(TripItem trip) {
        Glide.with(this)
                .load(Uri.parse(trip.getTripImage()))
                .into(tripImage);

        tripName.setText(trip.getTripName());
        tripDestination.setText(trip.getTripDestination());
        cost.setText(String.format(Locale.getDefault(), "%.2f", trip.getCost()));
        date.setText(trip.getDate().toString());
        requiresReservation.setChecked(trip.getRequiresReservation());
        tripDescription.setText(trip.getTripDescription());

        if (trip.getCategory() != null && category.getAdapter() != null) {
            @SuppressWarnings("unchecked")
            ArrayAdapter<String> adapter = (ArrayAdapter<String>) category.getAdapter();
            int position = adapter.getPosition(trip.getCategory().toString());
            if (position >= 0) {
                category.setSelection(position);
            }
        }
    }

    private void initViews() {
        tripImage = findViewById(R.id.trip_Image);
        tripName = findViewById(R.id.trip_name);
        tripDestination = findViewById(R.id.trip_destination);
        cost = findViewById(R.id.trip_cost);
        category = findViewById(R.id.category_spinner);
        date = findViewById(R.id.trip_date);
        requiresReservation = findViewById(R.id.requires_reservation);
        tripDescription = findViewById(R.id.trip_description);
        edit = findViewById(R.id.trip_edit);
        done = findViewById(R.id.trip_done);
        delete = findViewById(R.id.trip_delete);
    }

    private void initCategorySpinner() {
        ArrayAdapter<String> spinnerAdapter =
                new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, CATEGORIES);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        category.setAdapter(spinnerAdapter);
    }

    private void applyEditingState(boolean editing) {
        tripName.setEnabled(editing);
        tripDestination.setEnabled(editing);
        cost.setEnabled(editing);
        category.setEnabled(editing);
        date.setEnabled(editing);
        requiresReservation.setEnabled(editing);
        tripDescription.setEnabled(editing);

        done.setEnabled(editing);
        delete.setEnabled(!editing);
        edit.setEnabled(!editing);
    }

    private void restoreFromState(Bundle savedInstanceState) {
        isEditing = savedInstanceState.getBoolean("is_editing", false);

        tripName.setText(savedInstanceState.getString("name", tripName.getText().toString()));
        tripDestination.setText(savedInstanceState.getString("destination", tripDestination.getText().toString()));
        cost.setText(savedInstanceState.getString("cost", cost.getText().toString()));

        String savedCategory = savedInstanceState.getString("category", null);
        if (savedCategory != null && category.getAdapter() != null) {
            @SuppressWarnings("unchecked")
            ArrayAdapter<String> adapter = (ArrayAdapter<String>) category.getAdapter();
            int position = adapter.getPosition(savedCategory);
            if (position >= 0) {
                category.setSelection(position);
            }
        }

        date.setText(savedInstanceState.getString("date", date.getText().toString()));
        requiresReservation.setChecked(savedInstanceState.getBoolean(
                "requires_reservation", requiresReservation.isChecked()));
        tripDescription.setText(savedInstanceState.getString(
                "description", tripDescription.getText().toString()));
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);

        outState.putBoolean("is_editing", isEditing);
        outState.putString("name", tripName.getText().toString());
        outState.putString("destination", tripDestination.getText().toString());
        outState.putString("cost", cost.getText().toString());
        outState.putString(
                "category",
                category.getSelectedItem() != null ? category.getSelectedItem().toString() : null
        );
        outState.putString("date", date.getText().toString());
        outState.putBoolean("requires_reservation", requiresReservation.isChecked());
        outState.putString("description", tripDescription.getText().toString());
    }
}
