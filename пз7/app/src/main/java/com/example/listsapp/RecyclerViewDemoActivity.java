package com.example.listsapp;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class RecyclerViewDemoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recycler_view);

        List<State> states = new ArrayList<>();
        states.add(new State("Россия", "Москва", R.drawable.landscape));
        states.add(new State("Франция", "Париж", R.drawable.shapes));
        states.add(new State("Германия", "Берлин", R.drawable.landscape));
        states.add(new State("Италия", "Рим", R.drawable.shapes));

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        StateAdapter adapter = new StateAdapter(states, (state, position) ->
                Toast.makeText(this, state.getName(), Toast.LENGTH_SHORT).show());
        recyclerView.setAdapter(adapter);
    }
}
