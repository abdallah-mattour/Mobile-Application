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
    TripItem selectedTrip = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_trip_item_details);

        initViews();

        int tripId = getIntent().getIntExtra("trip_id", -1);


        for (TripItem t : tripItems) {
            if (t.getTripId() == tripId) {
                selectedTrip = t;
                break;
            }
        }
        if (selectedTrip != null) {
            bindTrip(selectedTrip);
        } else {
            finish();
        }
        date.setOnClickListener(v -> {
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
        });
        edit.setOnClickListener(v -> {
            tripName.setEnabled(true);
            tripDestination.setEnabled(true);
            cost.setEnabled(true);
            category.setEnabled(true);
            date.setEnabled(true);
            requiresReservation.setEnabled(true);
            tripDescription.setEnabled(true);
            done.setClickable(true);
            edit.setClickable(false);
            delete.setClickable(false);
        });
        done.setOnClickListener(v -> {
            if(tripName.getText().toString().isEmpty()|| tripDestination.getText().toString().isEmpty() ||
                    cost.getText().toString().isEmpty() || tripDescription.getText().toString().isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                return;
            }
            if(Integer.parseInt(cost.getText().toString()) < 0) {
                Toast.makeText(this, "Please enter a valid trip cost", Toast.LENGTH_SHORT).show();
                return;
            }

            selectedTrip.setTripName(tripName.getText().toString());
            selectedTrip.setTripDescription(tripDestination.getText().toString());
            selectedTrip.setCost(Double.parseDouble(cost.getText().toString()));
            selectedTrip.setCategory(Category.valueOf(category.getSelectedItem().toString()));
            selectedTrip.setDate(LocalDate.parse(date.getText().toString()));
            selectedTrip.setRequiresReservation(requiresReservation.isChecked());

            tripName.setEnabled(false);
            tripDestination.setEnabled(false);
            cost.setEnabled(false);
            category.setEnabled(false);
            date.setEnabled(false);
            requiresReservation.setEnabled(false);
            tripDescription.setEnabled(false);
            done.setClickable(false);
            edit.setClickable(true);
            delete.setClickable(true);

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
    private void bindTrip(TripItem trip) {
        Glide.with(this)
                .load(Uri.parse(trip.getTripImage()))
                .into(tripImage);



        tripName.setText(trip.getTripName());
        tripName.setEnabled(false);

        tripDestination.setText(trip.getTripDestination());
        tripDestination.setEnabled(false);

        cost.setText(String.format(Locale.getDefault(), "%.2f", trip.getCost()));
        cost.setEnabled(false);

        String[] filter = { "Transport", "Stay", "Food", "Activity", "Shopping","Tour"};
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, filter);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        category.setAdapter(spinnerAdapter);
        category.setSelection(spinnerAdapter.getPosition(trip.getCategory().toString()));
        category.setEnabled(false);

        date.setText(trip.getDate().toString());
        date.setEnabled(false);

        requiresReservation.setChecked(trip.getRequiresReservation());
        requiresReservation.setEnabled(false);


        tripDescription.setText(trip.getTripDescription());
        tripDescription.setEnabled(false);

        done.setClickable(false);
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

}
