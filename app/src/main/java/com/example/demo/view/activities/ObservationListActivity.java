package com.example.demo.view.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.demo.R;
import com.example.demo.model.Hike;
import com.example.demo.model.Observation;
import com.example.demo.view.adapters.ObservationAdapter;
import com.example.demo.viewmodel.ObservationViewModel;

import java.util.List;

public class ObservationListActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ObservationAdapter adapter;
    private ObservationViewModel viewModel;
    private Hike currentHike;
    private Button btnAddObservation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_observation_list);

        recyclerView = findViewById(R.id.recyclerObservations);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        btnAddObservation = findViewById(R.id.btnAddObservation);

        if (getIntent().hasExtra("hike")) {
            currentHike = (Hike) getIntent().getSerializableExtra("hike");
        } else {
            Toast.makeText(this, "Hike not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        Toast.makeText(this, "Hike: " + currentHike.getName(), Toast.LENGTH_SHORT).show();

        viewModel = new ViewModelProvider(this).get(ObservationViewModel.class);
        viewModel.init(this);

        adapter = new ObservationAdapter(null, new ObservationAdapter.OnItemClickListener() {
            @Override
            public void onEditClick(Observation obs) {
                Intent intent = new Intent(ObservationListActivity.this, ObservationFormActivity.class);
                intent.putExtra("hike", currentHike);
                intent.putExtra("observation", obs);
                startActivity(intent);
            }

            @Override
            public void onDeleteClick(Observation obs) {
                viewModel.deleteObservation(obs);
                Toast.makeText(ObservationListActivity.this, "Observation deleted", Toast.LENGTH_SHORT).show();
            }
        });
        recyclerView.setAdapter(adapter);

        viewModel.getObservations(currentHike.getId()).observe(this, observations -> {
            if (observations != null && !observations.isEmpty()) {
                adapter.updateData(observations);
            } else {
                adapter.updateData(null);
                Toast.makeText(this, "No observations yet", Toast.LENGTH_SHORT).show();
            }
        });

        btnAddObservation.setOnClickListener(v -> {
            Intent intent = new Intent(ObservationListActivity.this, ObservationFormActivity.class);
            intent.putExtra("hike", currentHike);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        viewModel.getObservations(currentHike.getId()).observe(this, observations -> {
            if (observations != null && !observations.isEmpty()) {
                adapter.updateData(observations);
            }
        });
    }
}
