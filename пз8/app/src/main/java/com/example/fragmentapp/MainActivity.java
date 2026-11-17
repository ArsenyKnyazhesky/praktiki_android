package com.example.fragmentapp;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity
        implements ListFragment.OnFragmentSendDataListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    @Override
    public void onSendData(String data) {
        DetailFragment fragment = (DetailFragment) getSupportFragmentManager()
                .findFragmentById(R.id.detail_container);
        if (fragment != null && fragment.isVisible()) {
            fragment.setSelectedItem(data);
        } else {
            Intent intent = new Intent(this, DetailActivity.class);
            intent.putExtra("SELECTED_ITEM", data);
            startActivity(intent);
        }
    }
}
