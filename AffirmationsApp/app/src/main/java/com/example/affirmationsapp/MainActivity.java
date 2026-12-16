package com.example.affirmationsapp;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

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

        // Initialize data with the 5 new images
        List<Affirmation> affirmationsList = new ArrayList<>();
        affirmationsList.add(new Affirmation(R.drawable.image1, R.string.affirmation1));
        affirmationsList.add(new Affirmation(R.drawable.image2, R.string.affirmation2));
        affirmationsList.add(new Affirmation(R.drawable.image3, R.string.affirmation3));
        affirmationsList.add(new Affirmation(R.drawable.image4, R.string.affirmation4));
        affirmationsList.add(new Affirmation(R.drawable.image5, R.string.affirmation5));

        RecyclerView recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new AffirmationAdapter(this, affirmationsList));
        recyclerView.setHasFixedSize(true);
    }
}