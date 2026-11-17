package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private TextView resultField;
    private TextView operationField;
    private EditText numberField;
    private double operand;
    private String lastOperation = "";
    private boolean resultShown = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        resultField = findViewById(R.id.resultField);
        operationField = findViewById(R.id.operationField);
        numberField = findViewById(R.id.numberField);
    }

    public void onNumberClick(View view) {
        String digit = ((Button) view).getText().toString();
        if (resultShown) {
            numberField.setText("");
            resultField.setText("0");
            lastOperation = "";
            resultShown = false;
        }
        numberField.setText(numberField.getText().toString() + digit);
    }

    public void onOperationClick(View view) {
        String operation = ((Button) view).getText().toString();
        performOperation(operation);
        operationField.setText(operation.equals("=") ? "" : operation);
        numberField.setText("");
    }

    private void performOperation(String operation) {
        double value = parseNumber();
        if (!lastOperation.isEmpty() && !resultShown) {
            switch (lastOperation) {
                case "+": operand += value; break;
                case "-": operand -= value; break;
                case "*": operand *= value; break;
                case "/": operand = value == 0 ? 0 : operand / value; break;
            }
        } else {
            operand = value;
        }
        resultField.setText(new DecimalFormat("0.######").format(operand));
        lastOperation = operation.equals("=") ? "" : operation;
        resultShown = operation.equals("=");
    }

    private double parseNumber() {
        String text = numberField.getText().toString().replace(',', '.');
        try {
            return Double.parseDouble(text);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putDouble("operand", operand);
        outState.putString("operation", lastOperation);
        outState.putString("number", numberField.getText().toString());
        outState.putString("result", resultField.getText().toString());
        outState.putBoolean("resultShown", resultShown);
    }

    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        operand = savedInstanceState.getDouble("operand");
        lastOperation = savedInstanceState.getString("operation", "");
        resultShown = savedInstanceState.getBoolean("resultShown");
        numberField.setText(savedInstanceState.getString("number", ""));
        resultField.setText(savedInstanceState.getString("result", "0"));
        operationField.setText(lastOperation);
    }
}
