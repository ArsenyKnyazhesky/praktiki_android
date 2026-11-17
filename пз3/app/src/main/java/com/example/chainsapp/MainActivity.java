package com.example.chainsapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

public class MainActivity extends AppCompatActivity {

    private final int[] styles = {
            ConstraintLayout.LayoutParams.CHAIN_SPREAD,
            ConstraintLayout.LayoutParams.CHAIN_SPREAD_INSIDE,
            ConstraintLayout.LayoutParams.CHAIN_PACKED
    };
    private int horizontalIndex = 1;
    private int verticalIndex = 2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView firstHorizontal = findViewById(R.id.h1);
        TextView firstVertical = findViewById(R.id.v1);

        Button horizontalButton = findViewById(R.id.horizontalButton);
        horizontalButton.setOnClickListener(v -> {
            horizontalIndex = (horizontalIndex + 1) % styles.length;
            ConstraintLayout.LayoutParams params =
                    (ConstraintLayout.LayoutParams) firstHorizontal.getLayoutParams();
            params.horizontalChainStyle = styles[horizontalIndex];
            firstHorizontal.setLayoutParams(params);
        });

        Button verticalButton = findViewById(R.id.verticalButton);
        verticalButton.setOnClickListener(v -> {
            verticalIndex = (verticalIndex + 1) % styles.length;
            ConstraintLayout.LayoutParams params =
                    (ConstraintLayout.LayoutParams) firstVertical.getLayoutParams();
            params.verticalChainStyle = styles[verticalIndex];
            firstVertical.setLayoutParams(params);
        });
    }
}
