package com.example.viewsapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ConstraintLayout layout = new ConstraintLayout(this);
        layout.setLayoutParams(new ConstraintLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        TextView text = new TextView(this);
        text.setId(View.generateViewId());
        text.setText("Интерфейс создан в коде Java");
        text.setTextSize(22);

        ConstraintLayout.LayoutParams textParams = new ConstraintLayout.LayoutParams(
                ConstraintLayout.LayoutParams.WRAP_CONTENT,
                ConstraintLayout.LayoutParams.WRAP_CONTENT);
        textParams.leftToLeft = ConstraintLayout.LayoutParams.PARENT_ID;
        textParams.topToTop = ConstraintLayout.LayoutParams.PARENT_ID;
        textParams.leftMargin = 32;
        textParams.topMargin = 80;
        text.setLayoutParams(textParams);
        layout.addView(text);

        Button button = new Button(this);
        button.setText("Открыть XML-разметку");
        ConstraintLayout.LayoutParams buttonParams = new ConstraintLayout.LayoutParams(
                ConstraintLayout.LayoutParams.WRAP_CONTENT,
                ConstraintLayout.LayoutParams.WRAP_CONTENT);
        buttonParams.leftToLeft = ConstraintLayout.LayoutParams.PARENT_ID;
        buttonParams.topToBottom = text.getId();
        buttonParams.leftMargin = 32;
        buttonParams.topMargin = 24;
        button.setLayoutParams(buttonParams);
        button.setOnClickListener(v -> startActivity(new Intent(this, SecondActivity.class)));
        layout.addView(button);

        setContentView(layout);
    }
}
