package com.codealpha.randomquotegenerator;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    TextView txtDate;

    TextView btnMotivation;
    TextView btnSuccess;
    TextView btnHappiness;
    TextView btnLife;

    Button btnNewQuote;

    String selectedCategory = "Motivation";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        txtDate = findViewById(R.id.txtDate);

        btnMotivation = findViewById(R.id.btnMotivation);
        btnSuccess = findViewById(R.id.btnSuccess);
        btnHappiness = findViewById(R.id.btnHappiness);
        btnLife = findViewById(R.id.btnLife);

        btnNewQuote = findViewById(R.id.btnNewQuote);

        displayCurrentDate();

        // Default selected category
        selectCategory("Motivation");

        // Category click listeners
        btnMotivation.setOnClickListener(v ->
                selectCategory("Motivation"));

        btnSuccess.setOnClickListener(v ->
                selectCategory("Success"));

        btnHappiness.setOnClickListener(v ->
                selectCategory("Happiness"));

        btnLife.setOnClickListener(v ->
                selectCategory("Life"));

        // Open Quote Page
        btnNewQuote.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    QuoteActivity.class
            );

            intent.putExtra("category", selectedCategory);

            startActivity(intent);
        });
    }

    // Select category and update UI
    private void selectCategory(String category) {

        selectedCategory = category;

        resetCategoryStyle();

        TextView selectedButton = null;

        switch (category) {

            case "Motivation":
                selectedButton = btnMotivation;
                break;

            case "Success":
                selectedButton = btnSuccess;
                break;

            case "Happiness":
                selectedButton = btnHappiness;
                break;

            case "Life":
                selectedButton = btnLife;
                break;
        }

        if (selectedButton != null) {

            selectedButton.setBackgroundColor(
                    android.graphics.Color.parseColor("#2563EB")
            );

            selectedButton.setTextColor(
                    android.graphics.Color.WHITE
            );
        }
    }

    // Reset all category styles
    private void resetCategoryStyle() {

        TextView[] categories = {
                btnMotivation,
                btnSuccess,
                btnHappiness,
                btnLife
        };

        for (TextView category : categories) {

            category.setBackgroundColor(
                    android.graphics.Color.parseColor("#EAF2FF")
            );

            category.setTextColor(
                    android.graphics.Color.parseColor("#2563EB")
            );
        }
    }

    // Display current date
    private void displayCurrentDate() {

        SimpleDateFormat dateFormat =
                new SimpleDateFormat(
                        "EEEE, MMMM dd",
                        Locale.getDefault()
                );

        String today = dateFormat.format(new Date());

        txtDate.setText(today.toUpperCase());
    }
}