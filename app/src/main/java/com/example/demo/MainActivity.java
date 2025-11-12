package com.example.demo;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.demo.view.activities.HikeFormActivity;
import com.example.demo.view.adapters.HikeAdapter;
import com.example.demo.viewmodel.HikeViewModel;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private HikeViewModel hikeViewModel;
    private RecyclerView rvHikes;
    private Button btnAddHike;
    private EditText etSearch;
    private HikeAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rvHikes = findViewById(R.id.rvHikes);
        btnAddHike = findViewById(R.id.btnAddHike);
        etSearch = findViewById(R.id.etSearch);

        hikeViewModel = new ViewModelProvider(this).get(HikeViewModel.class);
        hikeViewModel.init(this);

        adapter = new HikeAdapter(this, new ArrayList<>(), hikeViewModel);
        rvHikes.setLayoutManager(new LinearLayoutManager(this));
        rvHikes.setAdapter(adapter);

        hikeViewModel.getHikeListLiveData().observe(this, hikes -> adapter.updateData(hikes));

        btnAddHike.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, HikeFormActivity.class)));

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) { }

            @Override
            public void afterTextChanged(Editable s) {
                String keyword = s.toString().trim();
                if (keyword.isEmpty()) {
                    hikeViewModel.loadHikes();
                } else {
                    hikeViewModel.searchHikes(keyword).observe(MainActivity.this, hikes -> adapter.updateData(hikes));
                }
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        hikeViewModel.loadHikes();
    }
}
