package com.example.demo.view.activities;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.demo.R;
import com.example.demo.model.Hike;
import com.example.demo.model.Observation;
import com.example.demo.viewmodel.ObservationViewModel;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class ObservationFormActivity extends AppCompatActivity {

    private EditText etObservation, etComments, etTimestamp;
    private Button btnSave;

    private ObservationViewModel viewModel;
    private Hike currentHike;
    private Observation editingObservation = null;

    private Calendar calendar = Calendar.getInstance();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_observation_form);

        etObservation = findViewById(R.id.etObservation);
        etComments = findViewById(R.id.etComments);
        etTimestamp = findViewById(R.id.etTimestamp);
        btnSave = findViewById(R.id.btnSave);

        viewModel = new ViewModelProvider(this).get(ObservationViewModel.class);
        viewModel.init(this);

        if (getIntent().hasExtra("hike")) {
            currentHike = (Hike) getIntent().getSerializableExtra("hike");
        }

        if (getIntent().hasExtra("observation")) {
            editingObservation = (Observation) getIntent().getSerializableExtra("observation");
            etObservation.setText(editingObservation.getObservation());
            etComments.setText(editingObservation.getComments());
            etTimestamp.setText(editingObservation.getTimestamp());
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());
                calendar.setTime(sdf.parse(editingObservation.getTimestamp()));
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());
            etTimestamp.setText(sdf.format(calendar.getTime()));
        }

        etTimestamp.setOnClickListener(v -> pickDateTime());

        btnSave.setOnClickListener(v -> saveObservation());
    }

    private void pickDateTime() {
        DatePickerDialog datePicker = new DatePickerDialog(this,
                (view, year, month, dayOfMonth) -> {
                    calendar.set(Calendar.YEAR, year);
                    calendar.set(Calendar.MONTH, month);
                    calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                    pickTime();
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH));
        datePicker.show();
    }

    private void pickTime() {
        TimePickerDialog timePicker = new TimePickerDialog(this,
                (view, hourOfDay, minute) -> {
                    calendar.set(Calendar.HOUR_OF_DAY, hourOfDay);
                    calendar.set(Calendar.MINUTE, minute);
                    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());
                    etTimestamp.setText(sdf.format(calendar.getTime()));
                },
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                true);
        timePicker.show();
    }

    private void saveObservation() {
        String obsText = etObservation.getText().toString().trim();
        String comments = etComments.getText().toString().trim();
        String timestamp = etTimestamp.getText().toString().trim();

        if (TextUtils.isEmpty(obsText)) {
            etObservation.setError("Required");
            return;
        }

        if (editingObservation != null) {
            editingObservation.setObservation(obsText);
            editingObservation.setComments(comments);
            editingObservation.setTimestamp(timestamp);
            viewModel.updateObservation(editingObservation);
            Toast.makeText(this, "Observation updated", Toast.LENGTH_SHORT).show();
        } else {
            Observation newObs = new Observation(currentHike.getId(), obsText, timestamp, comments);
            viewModel.addObservation(newObs);
            Toast.makeText(this, "Observation added", Toast.LENGTH_SHORT).show();
        }
        finish();
    }
}
