package com.example.listsapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

public class ProductAdapter extends ArrayAdapter<Product> {

    public ProductAdapter(android.content.Context context, List<Product> products) {
        super(context, R.layout.list_item_product, products);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View view = convertView;
        if (view == null) {
            view = LayoutInflater.from(getContext()).inflate(R.layout.list_item_product, parent, false);
        }

        Product product = getItem(position);
        TextView nameText = view.findViewById(R.id.productName);
        TextView countText = view.findViewById(R.id.productCount);
        Button minusButton = view.findViewById(R.id.minusButton);
        Button plusButton = view.findViewById(R.id.plusButton);

        nameText.setText(product.getName());
        countText.setText(product.getCount() + " " + product.getUnit());

        minusButton.setOnClickListener(v -> {
            product.setCount(Math.max(0, product.getCount() - 1));
            countText.setText(product.getCount() + " " + product.getUnit());
        });
        plusButton.setOnClickListener(v -> {
            product.setCount(product.getCount() + 1);
            countText.setText(product.getCount() + " " + product.getUnit());
        });

        return view;
    }
}
