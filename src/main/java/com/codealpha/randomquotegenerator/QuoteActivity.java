package com.codealpha.randomquotegenerator;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class QuoteActivity extends AppCompatActivity {

    TextView txtQuote, txtAuthor;
    Button btnNewQuote, btnBack;

    QuoteDatabaseHelper databaseHelper;

    int previousQuoteId = -1;

    String selectedCategory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_quote);

        // Connect UI components
        txtQuote = findViewById(R.id.txtQuote);
        txtAuthor = findViewById(R.id.txtAuthor);

        btnNewQuote = findViewById(R.id.btnNewQuote);
        btnBack = findViewById(R.id.btnBack);

        // Get selected category from MainActivity
        selectedCategory = getIntent().getStringExtra("category");

        if (selectedCategory == null) {
            selectedCategory = "Motivation";
        }

        // Initialize database
        databaseHelper = new QuoteDatabaseHelper(this);

        // Display first random quote
        loadRandomQuote();

        // Generate another quote
        btnNewQuote.setOnClickListener(v -> loadRandomQuote());

        // Go back to home page
        btnBack.setOnClickListener(v -> finish());
    }

    // Load random quote from selected category
    private void loadRandomQuote() {

        Cursor cursor = databaseHelper.getRandomQuote(
                selectedCategory,
                previousQuoteId
        );

        if (cursor != null) {

            try {

                if (cursor.moveToFirst()) {

                    previousQuoteId = cursor.getInt(
                            cursor.getColumnIndexOrThrow("id")
                    );

                    String quote = cursor.getString(
                            cursor.getColumnIndexOrThrow("quote")
                    );

                    String author = cursor.getString(
                            cursor.getColumnIndexOrThrow("author")
                    );

                    txtQuote.setText(quote);

                    txtAuthor.setText("— " + author);

                } else {

                    Toast.makeText(
                            this,
                            "No quotes available in this category!",
                            Toast.LENGTH_SHORT
                    ).show();
                }

            } finally {

                cursor.close();
            }
        }
    }

    @Override
    protected void onDestroy() {

        super.onDestroy();

        if (databaseHelper != null) {
            databaseHelper.close();
        }
    }
}