package com.example.listsapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    private void open(Class<?> activity) {
        startActivity(new Intent(this, activity));
    }

    public void openListView(View view) { open(ListViewDemoActivity.class); }
    public void openSpinner(View view) { open(SpinnerDemoActivity.class); }
    public void openAutoComplete(View view) { open(AutoCompleteDemoActivity.class); }
    public void openGridView(View view) { open(GridViewDemoActivity.class); }
    public void openRecyclerView(View view) { open(RecyclerViewDemoActivity.class); }
}
