package com.example.demo.view.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.demo.R;
import com.example.demo.model.Observation;

import java.util.ArrayList;
import java.util.List;

public class ObservationAdapter extends RecyclerView.Adapter<ObservationAdapter.ObservationViewHolder> {

    public interface OnItemClickListener {
        void onEditClick(Observation obs);
        void onDeleteClick(Observation obs);
    }

    private List<Observation> list;
    private final OnItemClickListener listener;

    public ObservationAdapter(List<Observation> list, OnItemClickListener listener) {
        this.list = list != null ? list : new ArrayList<>();
        this.listener = listener;
    }

    @NonNull
    @Override
    public ObservationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_observation, parent, false);
        return new ObservationViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ObservationViewHolder holder, int position) {
        Observation obs = list.get(position);
        holder.tvObservation.setText(obs.getObservation());
        holder.tvTimestamp.setText(obs.getTimestamp());
        holder.tvComments.setText(obs.getComments() != null ? obs.getComments() : "");

        holder.btnEdit.setOnClickListener(v -> listener.onEditClick(obs));
        holder.btnDelete.setOnClickListener(v -> listener.onDeleteClick(obs));
    }

    @Override
    public int getItemCount() {
        return list.size();
    }


    public void updateData(List<Observation> newList) {
        if (newList != null) {
            list = newList;
        } else {
            list = new ArrayList<>();
        }
        notifyDataSetChanged();
    }

    public static class ObservationViewHolder extends RecyclerView.ViewHolder {
        TextView tvObservation, tvTimestamp, tvComments;
        Button btnEdit, btnDelete;

        public ObservationViewHolder(@NonNull View itemView) {
            super(itemView);
            tvObservation = itemView.findViewById(R.id.tvObservation);
            tvTimestamp = itemView.findViewById(R.id.tvTimestamp);
            tvComments = itemView.findViewById(R.id.tvComments);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
