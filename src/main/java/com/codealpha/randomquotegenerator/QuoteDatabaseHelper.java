package com.codealpha.randomquotegenerator;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class QuoteDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "QuotesDatabase.db";
    private static final int DATABASE_VERSION = 2;

    private static final String TABLE_QUOTES = "quotes";

    public QuoteDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String createTable = "CREATE TABLE " + TABLE_QUOTES +
                " (id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "quote TEXT, author TEXT, category TEXT)";

        db.execSQL(createTable);

        // MOTIVATION
        insertQuote(db, "Believe you can and you're halfway there.",
                "Theodore Roosevelt", "Motivation");

        insertQuote(db, "Dream big and dare to fail.",
                "Norman Vaughan", "Motivation");

        insertQuote(db, "Great things never come from comfort zones.",
                "Unknown", "Motivation");

        insertQuote(db, "Do what you can with what you have.",
                "Theodore Roosevelt", "Motivation");

        insertQuote(db, "Push yourself because no one else will do it for you.",
                "Unknown", "Motivation");


        // SUCCESS
        insertQuote(db, "Success is the sum of small efforts.",
                "Robert Collier", "Success");

        insertQuote(db, "Stay hungry, stay foolish.",
                "Steve Jobs", "Success");

        insertQuote(db, "Success doesn't come from what you do occasionally.",
                "Marie Forleo", "Success");

        insertQuote(db, "The secret of success is consistency.",
                "Unknown", "Success");

        insertQuote(db, "Great things take time.",
                "Unknown", "Success");


        // HAPPINESS
        insertQuote(db, "Happiness depends upon ourselves.",
                "Aristotle", "Happiness");

        insertQuote(db, "Happiness is a journey, not a destination.",
                "Unknown", "Happiness");

        insertQuote(db, "The purpose of our lives is to be happy.",
                "Dalai Lama", "Happiness");

        insertQuote(db, "Count your blessings, not your problems.",
                "Unknown", "Happiness");

        insertQuote(db, "Choose joy every single day.",
                "Unknown", "Happiness");


        // LIFE
        insertQuote(db, "Every moment is a fresh beginning.",
                "T.S. Eliot", "Life");

        insertQuote(db, "Life is what happens when you're busy making plans.",
                "John Lennon", "Life");

        insertQuote(db, "Make each day your masterpiece.",
                "John Wooden", "Life");

        insertQuote(db, "Never stop learning because life never stops teaching.",
                "Unknown", "Life");

        insertQuote(db, "Difficult roads often lead to beautiful destinations.",
                "Unknown", "Life");
    }

    private void insertQuote(SQLiteDatabase db,
                             String quote,
                             String author,
                             String category) {

        ContentValues values = new ContentValues();

        values.put("quote", quote);
        values.put("author", author);
        values.put("category", category);

        db.insert(TABLE_QUOTES, null, values);
    }

    // Get random quote from selected category
    public Cursor getRandomQuote(String category, int previousQuoteId) {

        SQLiteDatabase db = this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM quotes WHERE category = ? " +
                        "AND id != ? ORDER BY RANDOM() LIMIT 1",
                new String[]{
                        category,
                        String.valueOf(previousQuoteId)
                }
        );
    }

    // Add new quote
    public void addQuote(String quote, String author, String category) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put("quote", quote);
        values.put("author", author);
        values.put("category", category);

        db.insert(TABLE_QUOTES, null, values);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db,
                          int oldVersion,
                          int newVersion) {

        if (oldVersion < 2) {

            db.execSQL(
                    "ALTER TABLE quotes ADD COLUMN category TEXT NOT NULL DEFAULT 'Motivation'"
            );

            // Categorize existing quotes
            db.execSQL("UPDATE quotes SET category='Success' WHERE id IN (3,7,10)");

            db.execSQL("UPDATE quotes SET category='Life' WHERE id IN (4,9)");

            // Add additional quotes for existing installations
            insertQuote(db, "Success doesn't come from what you do occasionally.",
                    "Marie Forleo", "Success");

            insertQuote(db, "The secret of success is consistency.",
                    "Unknown", "Success");

            insertQuote(db, "Happiness depends upon ourselves.",
                    "Aristotle", "Happiness");

            insertQuote(db, "Happiness is a journey, not a destination.",
                    "Unknown", "Happiness");

            insertQuote(db, "The purpose of our lives is to be happy.",
                    "Dalai Lama", "Happiness");

            insertQuote(db, "Count your blessings, not your problems.",
                    "Unknown", "Happiness");

            insertQuote(db, "Choose joy every single day.",
                    "Unknown", "Happiness");

            insertQuote(db, "Life is what happens when you're busy making plans.",
                    "John Lennon", "Life");

            insertQuote(db, "Every moment is a fresh beginning.",
                    "T.S. Eliot", "Life");

            insertQuote(db, "Make each day your masterpiece.",
                    "John Wooden", "Life");
        }
    }
}