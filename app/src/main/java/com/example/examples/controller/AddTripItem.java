package com.example.examples.controller;

import static com.example.examples.MainActivity.tripItems;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;

import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.example.examples.Category;
import com.example.examples.R;
import com.example.examples.TripItem;

import java.time.LocalDate;
import java.util.Calendar;


public class AddTripItem extends AppCompatActivity {

    private ImageView tripImage;
    private TextView tripName;
    private TextView tripDestination;
    private Spinner category;
    private EditText date;
    private TextView cost;
    private CheckBox requiresReservation;
    private EditText tripDescription;
    private Button addTrip;
    private int id = 1000;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_trip_item);
        setUp();

        tripImage.setOnClickListener(v ->{
            openGallery();
        } );
        date.setOnClickListener(v -> {
            final Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog dialog = new DatePickerDialog(AddTripItem.this,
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
        addTrip.setOnClickListener(v -> {
            if(selectedImageUri == null) {
                Toast.makeText(this, "Please select an image", Toast.LENGTH_SHORT).show();
                return;
            }
            android.util.Log.d("DEBUG_TRIP", "Saving image URI = " + selectedImageUri);

            if(tripName.getText().toString().isEmpty()) {
                Toast.makeText(this, "Please enter a trip name", Toast.LENGTH_SHORT).show();
                return;
            }
            if(tripDestination.getText().toString().isEmpty()) {
                Toast.makeText(this, "Please enter a trip destination", Toast.LENGTH_SHORT).show();
                return;
            }
            if(cost.getText().toString().isEmpty()) {
                Toast.makeText(this, "Please enter a trip cost", Toast.LENGTH_SHORT).show();
                return;
            }
            if(Integer.parseInt(cost.getText().toString()) < 0) {
                Toast.makeText(this, "Please enter a valid trip cost", Toast.LENGTH_SHORT).show();
                return;
            }
            if(date.getText().toString().isEmpty()) {
                Toast.makeText(this, "Please enter a trip date", Toast.LENGTH_SHORT).show();
                return;
            }
            if (category.getSelectedItem() == null) {
                Toast.makeText(this, "Please select a category", Toast.LENGTH_SHORT).show();
                return;
            }

            LocalDate parsedDate = LocalDate.parse(date.getText().toString());

            tripItems.add(new TripItem(id,selectedImageUri.toString(),tripName.getText().toString(),
                    tripDestination.getText().toString(), Category.valueOf(category.getSelectedItem().toString()),
                    parsedDate,Double.parseDouble(cost.getText().toString()),requiresReservation.isChecked(),
                    tripDescription.getText().toString()));
            id++;
            Intent result = new Intent();
            setResult(RESULT_OK, result);
            finish();
        });

    }
    private void openGallery() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.setType("image/*");

        // Allow persistable permissions
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        intent.addFlags(Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION);

        pickImageLauncher.launch(intent);
    }

    private void setUp() {
        tripImage = findViewById(R.id.trip_Image);
        tripName = findViewById(R.id.trip_name);
        tripDestination = findViewById(R.id.trip_destination);
        cost = findViewById(R.id.trip_cost);
        category = findViewById(R.id.category_spinner);
        String[] filter = { "Transport", "Stay", "Food", "Activity", "Shopping","Tour"};
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, filter);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        category.setAdapter(spinnerAdapter);
        date = findViewById(R.id.trip_date);
        requiresReservation = findViewById(R.id.requires_reservation);
        tripDescription = findViewById(R.id.trip_description);
        addTrip = findViewById(R.id.btn_add_trip);
    }
    Uri selectedImageUri;
    private final ActivityResultLauncher<Intent> pickImageLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    result -> {
                        if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                            Intent data = result.getData();
                            Uri uri = data.getData();


                            final int takeFlags = data.getFlags()
                                    & (Intent.FLAG_GRANT_READ_URI_PERMISSION
                                    | Intent.FLAG_GRANT_WRITE_URI_PERMISSION);

                            try {
                                getContentResolver().takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION);
                            } catch (SecurityException e) {
                                e.printStackTrace();
                            }

                            selectedImageUri = uri;
                            tripImage.setImageURI(selectedImageUri); // preview
                        }
                    }
            );

}