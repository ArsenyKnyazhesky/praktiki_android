package com.example.resourcesapp;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    private EditText nameField;
    private TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        nameField = findViewById(R.id.nameField);
        resultText = findViewById(R.id.resultText);
    }

    public void showResources(View view) {
        String name = nameField.getText().toString();
        if (name.isEmpty()) {
            name = "студент";
        }

        Calendar now = Calendar.getInstance();
        String welcome = getString(R.string.welcome_message,
                name, now.get(Calendar.HOUR_OF_DAY), now.get(Calendar.MINUTE));
        String flowers = getResources().getQuantityString(R.plurals.flowers, 21, 21);
        String[] languages = getResources().getStringArray(R.array.languages);
        float margin = getResources().getDimension(R.dimen.horizontal_margin);
        int color = ContextCompat.getColor(this, R.color.text_color);

        StringBuilder text = new StringBuilder();
        text.append(welcome).append('\n');
        text.append(flowers).append('\n');
        text.append("Языки: ");
        for (String language : languages) {
            text.append(language).append(" ");
        }
        text.append('\n');
        text.append("Отступ из ресурсов: ").append((int) margin).append(" px").append('\n');
        text.append("Цвет из ресурсов: #").append(Integer.toHexString(color));

        resultText.setText(text.toString());
    }
}
