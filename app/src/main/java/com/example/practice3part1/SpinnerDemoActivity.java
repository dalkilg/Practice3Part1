package com.example.practice3part1;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SpinnerDemoActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_spinner_demo);

        Spinner spinner = findViewById(R.id.demoSpinner);
        TextView selectedTextView = findViewById(R.id.spinnerSelectedTextView);

        String[] spinnerValues = getResources().getStringArray(R.array.spinner_values);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                spinnerValues
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        spinner.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, android.view.View view, int position, long id) {
                selectedTextView.setText(getString(R.string.selected_spinner_item, spinnerValues[position]));
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {
                selectedTextView.setText("");
            }
        });
    }
}
