package com.example.examples;

import static com.example.examples.Category.Activity;
import static com.example.examples.Category.Food;
import static com.example.examples.Category.Stay;
import static com.example.examples.Category.Tour;
import static com.example.examples.Category.Transport;

import android.content.Intent;

import android.os.Bundle;

import android.widget.Button;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


import com.example.examples.controller.AddTripItem;
import com.example.examples.controller.SearchTripItem;
import com.example.examples.controller.TripItemAdapter;
import com.example.examples.controller.TripItemDetails;

import java.time.LocalDate;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    public static ArrayList<TripItem> tripItems = new ArrayList<>();
    private RecyclerView recycler;
    private TripItemAdapter adapter;
    private Button addButton;
    private Button searchButton;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        TripItem tripItem = new TripItem(1, "https://www.theglobetrottingdetective.com/wp-content/uploads/2021/07/Best-Lake-Quotes-and-Lake-Captions-for-Instagram-Varenna-town-Como-Lake-district-Italy-Europe.jpg", "Tour in Italy", "Rome", Tour, LocalDate.now(), 100.0, true, "This is a description");
        TripItem tripItem2 = new TripItem(2, "https://media.architecturaldigest.com/photos/5783da093cba0f2e2ca06bab/master/w_1600,c_limit/Shangri-La%202.jpg", "Tour in France", "Paris", Stay, LocalDate.now(), 200.0, false, "This is a description");
        TripItem tripItem3 = new TripItem(3, "https://media.architecturaldigest.com/photos/5783da093cba0f2e2ca06bab/master/w_1600,c_limit/Shangri-La%202.jpg", "Tour in Spain", "Madrid", Activity, LocalDate.now(), 500.0, false, "This is a description");
        TripItem tripItem5 = new TripItem(5, "https://images.pexels.com/photos/460376/pexels-photo-460376.jpeg", "Tour in United Kingdom", "London", Food, LocalDate.now(), 250.0, false, "Explore London’s iconic landmarks and museums.");
        TripItem tripItem6 = new TripItem(6, "https://images.pexels.com/photos/338515/pexels-photo-338515.jpeg", "Tour in Switzerland", "Zurich", Tour, LocalDate.now(), 400.0, true, "Enjoy the Swiss Alps and crystal-clear lakes.");

        TripItem tripItem7 = new TripItem(
                7,
                "https://images.pexels.com/photos/208745/pexels-photo-208745.jpeg",
                "Beach Holiday in Greece",
                "Santorini",
                Stay,
                LocalDate.now(),
                350.0,
                true,
                "Relax on beautiful beaches with stunning sunsets."
        );

        TripItem tripItem8 = new TripItem(
                8,
                "https://images.pexels.com/photos/208701/pexels-photo-208701.jpeg",
                "Tour in Netherlands",
                "Amsterdam",
                Transport,
                LocalDate.now(),
                220.0,
                false,
                "Canal cruises and charming old streets."
        );

        TripItem tripItem9 = new TripItem(
                9,
                "https://images.pexels.com/photos/373912/pexels-photo-373912.jpeg",
                "Tour in Turkey",
                "Istanbul",
                Tour,
                LocalDate.now(),
                180.0,
                true,
                "Experience the blend of European and Asian cultures."
        );

        TripItem tripItem10 = new TripItem(
                10,
                "https://images.pexels.com/photos/460680/pexels-photo-460680.jpeg",
                "City Break in Czech Republic",
                "Prague",
                Stay,
                LocalDate.now(),
                210.0,
                false,
                "Walk through fairy-tale streets and castles."
        );
        TripItem tripItem4 = new TripItem(
                15,
                "https://images.pexels.com/photos/753626/pexels-photo-753626.jpeg",
                "Tour in UAE",
                "Dubai",
                Tour,
                LocalDate.now(),
                650.0,
                true,
                "Skyscrapers, desert safari, and luxury shopping."
        );
        tripItems.add(tripItem);
        tripItems.add(tripItem2);
        tripItems.add(tripItem3);
        tripItems.add(tripItem4);
        tripItems.add(tripItem5);
        tripItems.add(tripItem6);
        tripItems.add(tripItem7);
        tripItems.add(tripItem8);
        tripItems.add(tripItem9);
        tripItems.add(tripItem10);

        setUp();

        addButton.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, AddTripItem.class));
        });
        searchButton.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, SearchTripItem.class));
        });


    }

    private void setUp() {
        searchButton = findViewById(R.id.trip_search_button);
        addButton = findViewById(R.id.trip_add_button);

        recycler = findViewById(R.id.trip_item_view);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setHasFixedSize(true);

    }

    @Override
    protected void onStart() {
        super.onStart();
        adapter = new TripItemAdapter(
                tripItems,
                trip -> {
                    Intent intent = new Intent(MainActivity.this, TripItemDetails.class);
                    intent.putExtra("trip_id", trip.getTripId());
                    startActivity(intent);
                    finish();
                }
        );
        recycler.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        adapter.notifyDataSetChanged();
    }
}