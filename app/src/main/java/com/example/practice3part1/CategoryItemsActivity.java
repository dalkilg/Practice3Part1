package com.example.practice3part1;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Collections;

public class CategoryItemsActivity extends AppCompatActivity {
    private final ArrayList<String> items = new ArrayList<>();
    private final ArrayList<String> selectedItems = new ArrayList<>();

    private ArrayAdapter<String> itemsAdapter;
    private ListView itemsListView;
    private EditText newItemEditText;
    private TextView categoryTitle;
    private TextView categoryInfo;
    private boolean editableCategory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category_items);

        categoryTitle = findViewById(R.id.categoryTitleTextView);
        categoryInfo = findViewById(R.id.categoryInfoTextView);
        itemsListView = findViewById(R.id.itemsListView);
        newItemEditText = findViewById(R.id.newItemEditText);
        Button addButton = findViewById(R.id.addButton);
        Button removeButton = findViewById(R.id.removeButton);

        String categoryName = getIntent().getStringExtra(MainActivity.EXTRA_CATEGORY_NAME);
        if (categoryName == null) {
            categoryName = "";
        }

        categoryTitle.setText(getString(R.string.category_items_title, categoryName));
        editableCategory = "Яблоки".equals(categoryName);

        Collections.addAll(items, getInitialItems(categoryName));

        if (editableCategory) {
            categoryInfo.setText(R.string.editable_category_label);
            itemsListView.setChoiceMode(ListView.CHOICE_MODE_MULTIPLE);
            itemsAdapter = new ArrayAdapter<>(
                    this,
                    android.R.layout.simple_list_item_multiple_choice,
                    items
            );
            itemsListView.setOnItemClickListener((parent, view, position, id) -> {
                String selectedItem = itemsAdapter.getItem(position);
                if (selectedItem == null) {
                    return;
                }
                if (itemsListView.isItemChecked(position)) {
                    selectedItems.add(selectedItem);
                } else {
                    selectedItems.remove(selectedItem);
                }
            });
        } else {
            categoryInfo.setText(R.string.non_editable_category_label);
            itemsAdapter = new ArrayAdapter<>(
                    this,
                    android.R.layout.simple_list_item_1,
                    items
            );
            newItemEditText.setVisibility(View.GONE);
            addButton.setVisibility(View.GONE);
            removeButton.setVisibility(View.GONE);
        }

        itemsListView.setAdapter(itemsAdapter);

        addButton.setOnClickListener(v -> addItem());
        removeButton.setOnClickListener(v -> removeSelectedItems());
    }

    private String[] getInitialItems(String categoryName) {
        if ("Яблоки".equals(categoryName)) {
            return getResources().getStringArray(R.array.apple_items);
        }
        if ("Груши".equals(categoryName)) {
            return getResources().getStringArray(R.array.pear_items);
        }
        return getResources().getStringArray(R.array.orange_items);
    }

    private void addItem() {
        if (!editableCategory) {
            return;
        }
        String newItem = newItemEditText.getText().toString().trim();
        if (newItem.isEmpty()) {
            return;
        }
        itemsAdapter.add(newItem);
        newItemEditText.setText("");
        itemsAdapter.notifyDataSetChanged();
    }

    private void removeSelectedItems() {
        if (!editableCategory) {
            return;
        }
        if (selectedItems.isEmpty()) {
            Toast.makeText(this, "Сначала отметьте элементы для удаления", Toast.LENGTH_SHORT).show();
            return;
        }
        ArrayList<String> removeCopy = new ArrayList<>(selectedItems);
        for (String item : removeCopy) {
            itemsAdapter.remove(item);
        }
        itemsListView.clearChoices();
        selectedItems.clear();
        itemsAdapter.notifyDataSetChanged();
    }
}
