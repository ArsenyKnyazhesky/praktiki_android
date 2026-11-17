package com.example.listsapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class StateAdapter extends RecyclerView.Adapter<StateAdapter.StateHolder> {

    public interface OnStateClick {
        void onStateClick(State state, int position);
    }

    private final List<State> states;
    private final OnStateClick listener;

    public StateAdapter(List<State> states, OnStateClick listener) {
        this.states = states;
        this.listener = listener;
    }

    @NonNull
    @Override
    public StateHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.list_item_state, parent, false);
        return new StateHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StateHolder holder, int position) {
        State state = states.get(position);
        holder.flag.setImageResource(state.getFlag());
        holder.name.setText(state.getName());
        holder.capital.setText(state.getCapital());
        holder.itemView.setOnClickListener(v -> listener.onStateClick(state, position));
    }

    @Override
    public int getItemCount() {
        return states.size();
    }

    static class StateHolder extends RecyclerView.ViewHolder {
        final ImageView flag;
        final TextView name;
        final TextView capital;

        StateHolder(View itemView) {
            super(itemView);
            flag = itemView.findViewById(R.id.flagImage);
            name = itemView.findViewById(R.id.stateName);
            capital = itemView.findViewById(R.id.stateCapital);
        }
    }
}
