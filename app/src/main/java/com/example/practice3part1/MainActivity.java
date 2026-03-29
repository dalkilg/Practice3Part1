package com.example.practice3part1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    public static final String EXTRA_CATEGORY_NAME = "extra_category_name";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView categoryList = findViewById(R.id.categoryListView);
        String[] categories = getResources().getStringArray(R.array.product_categories);
        ArrayAdapter<String> categoryAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                categories
        );
        categoryList.setAdapter(categoryAdapter);
        categoryList.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(MainActivity.this, CategoryItemsActivity.class);
            intent.putExtra(EXTRA_CATEGORY_NAME, categories[position]);
            startActivity(intent);
        });

        Button recyclerButton = findViewById(R.id.openRecyclerButton);
        Button scrollButton = findViewById(R.id.openScrollButton);
        Button spinnerButton = findViewById(R.id.openSpinnerButton);

        recyclerButton.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, RecyclerDemoActivity.class))
        );
        scrollButton.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ScrollDemoActivity.class))
        );
        spinnerButton.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, SpinnerDemoActivity.class))
        );
    }
}