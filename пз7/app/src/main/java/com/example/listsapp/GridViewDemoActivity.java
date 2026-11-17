package com.example.listsapp;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.GridView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class GridViewDemoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_grid_view);

        String[] items = {"Яблоко", "Груша", "Слива", "Вишня", "Манго", "Лимон"};
        GridView gridView = findViewById(R.id.gridView);
        gridView.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, items));

        gridView.setOnItemClickListener((parent, view, position, id) ->
                Toast.makeText(this, items[position], Toast.LENGTH_SHORT).show());
    }
}
