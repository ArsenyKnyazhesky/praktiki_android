package com.example.listsapp;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.MultiAutoCompleteTextView;
import androidx.appcompat.app.AppCompatActivity;

public class AutoCompleteDemoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_auto_complete);

        String[] words = {"Андроид", "Апельсин", "Арбуз", "Банан", "Букет", "Виноград"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_dropdown_item_1line, words);

        AutoCompleteTextView oneWord = findViewById(R.id.oneWord);
        oneWord.setAdapter(adapter);

        MultiAutoCompleteTextView manyWords = findViewById(R.id.manyWords);
        manyWords.setAdapter(adapter);
        manyWords.setTokenizer(new MultiAutoCompleteTextView.CommaTokenizer());
    }
}
