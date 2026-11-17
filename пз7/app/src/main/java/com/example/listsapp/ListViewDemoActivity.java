package com.example.listsapp;

import android.os.Bundle;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ListViewDemoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_view);

        List<Product> products = new ArrayList<>(Arrays.asList(
                new Product("Хлеб", 2, "шт"),
                new Product("Молоко", 1, "л"),
                new Product("Яблоки", 5, "шт"),
                new Product("Сахар", 1, "кг")
        ));

        ListView listView = findViewById(R.id.productList);
        listView.setAdapter(new ProductAdapter(this, products));
    }
}
