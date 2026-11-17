package com.example.fragmentapp;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ContentFragment extends Fragment {

    public ContentFragment() {
        super(R.layout.fragment_content);
    }

    @Override
    public void onAttach(@NonNull android.content.Context context) {
        super.onAttach(context);
        Log.d("ContentFragment", "onAttach");
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d("ContentFragment", "onCreate");
    }

    @Override
    public void onStart() {
        super.onStart();
        Log.d("ContentFragment", "onStart");
    }

    @Override
    public void onResume() {
        super.onResume();
        Log.d("ContentFragment", "onResume");
    }

    @Override
    public void onPause() {
        super.onPause();
        Log.d("ContentFragment", "onPause");
    }

    @Override
    public void onStop() {
        super.onStop();
        Log.d("ContentFragment", "onStop");
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        Log.d("ContentFragment", "onDestroyView");
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        Log.d("ContentFragment", "onDestroy");
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        TextView contentText = view.findViewById(R.id.contentText);
        Button dateButton = view.findViewById(R.id.dateButton);
        dateButton.setOnClickListener(v -> {
            String date = new SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault())
                    .format(new Date());
            contentText.setText(date);
        });
    }
}
