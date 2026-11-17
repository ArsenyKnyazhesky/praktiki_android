package com.example.imagesapp;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;
import java.io.InputStream;

public class MainActivity extends AppCompatActivity {

    private ImageView imageView;
    private int scaleIndex = 0;
    private final ImageView.ScaleType[] scaleTypes = {
            ImageView.ScaleType.FIT_CENTER,
            ImageView.ScaleType.FIT_XY,
            ImageView.ScaleType.CENTER,
            ImageView.ScaleType.CENTER_CROP
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        imageView = findViewById(R.id.imageView);
    }

    public void changeScale(View view) {
        scaleIndex = (scaleIndex + 1) % scaleTypes.length;
        imageView.setScaleType(scaleTypes[scaleIndex]);
    }

    public void loadDrawable(View view) {
        Drawable drawable = ResourcesCompat.getDrawable(getResources(),
                R.drawable.shapes, null);
        imageView.setImageDrawable(drawable);
    }

    public void loadFromAssets(View view) {
        try {
            InputStream stream = getApplicationContext().getAssets().open("from_assets.png");
            Drawable drawable = Drawable.createFromStream(stream, null);
            imageView.setImageDrawable(drawable);
            stream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
