package com.example.demo.view.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.demo.R;
import com.example.demo.model.Hike;
import com.example.demo.view.activities.HikeFormActivity;
import com.example.demo.view.activities.ObservationListActivity;
import com.example.demo.viewmodel.HikeViewModel;

import java.util.List;

public class HikeAdapter extends RecyclerView.Adapter<HikeAdapter.HikeViewHolder> {

    private List<Hike> hikes;
    private Context context;
    private HikeViewModel viewModel;

    public HikeAdapter(Context context, List<Hike> hikes, HikeViewModel viewModel) {
        this.context = context;
        this.hikes = hikes;
        this.viewModel = viewModel;
    }

    @NonNull
    @Override
    public HikeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_hike, parent, false);
        return new HikeViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull HikeViewHolder holder, int position) {
        Hike hike = hikes.get(position);

        holder.tvName.setText("Name: " + hike.getName());
        holder.tvLocation.setText("Address: " + hike.getLocation());
        holder.tvDate.setText("Date: " + hike.getDate());
        holder.tvParking.setText("Parking: " + (hike.isParkingAvailable() ? "Yes" : "No"));
        holder.tvLength.setText("Distance: " + hike.getLength());
        holder.tvDifficulty.setText("Difficult: " + hike.getDifficulty());
        holder.tvDescription.setText("Description: " + hike.getDescription());

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, ObservationListActivity.class);
            intent.putExtra("hike", hike);
            context.startActivity(intent);
        });


        holder.btnEdit.setOnClickListener(v -> {
            Intent intent = new Intent(context, HikeFormActivity.class);
            intent.putExtra("hike", hike);
            context.startActivity(intent);
        });

        holder.btnDelete.setOnClickListener(v -> {
            new androidx.appcompat.app.AlertDialog.Builder(context)
                    .setTitle("Accept deleting?")
                    .setMessage("Do you want to remove this hike \"" + hike.getName() + "\" ?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        viewModel.deleteHike(hike.getId());
                        Toast.makeText(context, "Hike deleted", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("No", (dialog, which) -> {
                        dialog.dismiss();
                    })
                    .show();
        });

    }

    @Override
    public int getItemCount() {
        return hikes.size();
    }

    public void updateData(List<Hike> newHikes) {
        this.hikes = newHikes;
        notifyDataSetChanged();
    }

    static class HikeViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvLocation, tvDate, tvParking, tvLength, tvDifficulty, tvDescription;
        ImageButton btnEdit, btnDelete;

        public HikeViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvLocation = itemView.findViewById(R.id.tvLocation);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvParking = itemView.findViewById(R.id.tvParking);
            tvLength = itemView.findViewById(R.id.tvLength);
            tvDifficulty = itemView.findViewById(R.id.tvDifficulty);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
