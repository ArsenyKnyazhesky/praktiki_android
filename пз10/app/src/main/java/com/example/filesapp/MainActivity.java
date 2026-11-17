package com.example.filesapp;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;

public class MainActivity extends AppCompatActivity {

    private static final String FILE_NAME = "content.txt";
    private EditText textField;
    private TextView statusText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        textField = findViewById(R.id.textField);
        statusText = findViewById(R.id.statusText);
    }

    public void saveInternal(View view) {
        writeFile(new File(getFilesDir(), FILE_NAME));
        statusText.setText("Сохранено: " + getFilesDir() + "/" + FILE_NAME);
    }

    public void loadInternal(View view) {
        textField.setText(readFile(new File(getFilesDir(), FILE_NAME)));
    }

    public void saveExternal(View view) {
        File folder = getExternalFilesDir(null);
        if (folder == null) {
            statusText.setText("Внешнее хранилище недоступно");
            return;
        }
        writeFile(new File(folder, FILE_NAME));
        statusText.setText("Сохранено: " + folder + "/" + FILE_NAME);
    }

    public void loadExternal(View view) {
        File folder = getExternalFilesDir(null);
        if (folder != null) {
            textField.setText(readFile(new File(folder, FILE_NAME)));
        }
    }

    public void showFileList(View view) {
        StringBuilder result = new StringBuilder("Файлы приложения:\n");
        for (String name : fileList()) {
            result.append(name).append('\n');
        }
        statusText.setText(result.toString());
    }

    private void writeFile(File file) {
        try (FileOutputStream stream = new FileOutputStream(file)) {
            stream.write(textField.getText().toString().getBytes(StandardCharsets.UTF_8));
        } catch (Exception e) {
            statusText.setText("Ошибка записи: " + e.getMessage());
        }
    }

    private String readFile(File file) {
        StringBuilder content = new StringBuilder();
        try (FileInputStream stream = new FileInputStream(file)) {
            byte[] buffer = new byte[4096];
            int bytes;
            while ((bytes = stream.read(buffer)) != -1) {
                content.append(new String(buffer, 0, bytes, StandardCharsets.UTF_8));
            }
        } catch (Exception e) {
            statusText.setText("Файл не найден");
        }
        return content.toString();
    }
}
