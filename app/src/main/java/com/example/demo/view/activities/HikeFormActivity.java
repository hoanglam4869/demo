package com.example.demo.view.activities;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.demo.R;
import com.example.demo.model.Hike;
import com.example.demo.viewmodel.HikeViewModel;

import java.util.Calendar;

public class HikeFormActivity extends AppCompatActivity {

    private EditText etName, etLocation, etDate, etLength, etDescription;
    private RadioGroup rgParking;
    private Spinner spinnerDifficulty;
    private Button btnSave;

    private HikeViewModel hikeViewModel;
    private Hike editingHike = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hike_form);

        etName = findViewById(R.id.etName);
        etLocation = findViewById(R.id.etLocation);
        etDate = findViewById(R.id.etDate);
        etLength = findViewById(R.id.etLength);
        etDescription = findViewById(R.id.etDescription);
        rgParking = findViewById(R.id.rgParking);
        spinnerDifficulty = findViewById(R.id.spinnerDifficulty);
        btnSave = findViewById(R.id.btnSave);

        hikeViewModel = new ViewModelProvider(this).get(HikeViewModel.class);
        hikeViewModel.init(this);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.difficulty_array, android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDifficulty.setAdapter(adapter);

        etDate.setOnClickListener(v -> showDatePicker());

        if (getIntent().hasExtra("hike")) {
            editingHike = (Hike) getIntent().getSerializableExtra("hike");
            fillForm(editingHike, adapter);
        }

        btnSave.setOnClickListener(v -> saveHike());
    }

    private void showDatePicker() {
        Calendar c = Calendar.getInstance();
        DatePickerDialog dpd = new DatePickerDialog(this,
                (view, year, month, dayOfMonth) -> {
                    String date = String.format("%02d/%02d/%04d", dayOfMonth, month + 1, year);
                    etDate.setText(date);
                },
                c.get(Calendar.YEAR),
                c.get(Calendar.MONTH),
                c.get(Calendar.DAY_OF_MONTH));
        dpd.show();
    }

    private void fillForm(Hike hike, ArrayAdapter<CharSequence> adapter) {
        etName.setText(hike.getName());
        etLocation.setText(hike.getLocation());
        etDate.setText(hike.getDate());
        etLength.setText(hike.getLength());
        etDescription.setText(hike.getDescription());

        int spinnerPosition = adapter.getPosition(hike.getDifficulty());
        spinnerDifficulty.setSelection(spinnerPosition);

        if (hike.isParkingAvailable()) {
            ((RadioButton) findViewById(R.id.rbYes)).setChecked(true);
        } else {
            ((RadioButton) findViewById(R.id.rbNo)).setChecked(true);
        }
    }

    private void saveHike() {
        String name = etName.getText().toString().trim();
        String location = etLocation.getText().toString().trim();
        String date = etDate.getText().toString().trim();
        String length = etLength.getText().toString().trim();
        String difficulty = spinnerDifficulty.getSelectedItem().toString();
        String description = etDescription.getText().toString().trim();
        boolean parkingAvailable = rgParking.getCheckedRadioButtonId() == R.id.rbYes;

        if (TextUtils.isEmpty(name)) { etName.setError("Required"); return; }
        if (TextUtils.isEmpty(location)) { etLocation.setError("Required"); return; }
        if (TextUtils.isEmpty(date)) { etDate.setError("Required"); return; }
        if (TextUtils.isEmpty(length)) { etLength.setError("Required"); return; }
        if (rgParking.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, "Please select parking option", Toast.LENGTH_SHORT).show();
            return;
        }

        Hike tempHike = new Hike(name, location, date, parkingAvailable, length, difficulty, description);

        showConfirmationDialog(tempHike);
    }

    private void showConfirmationDialog(Hike hike) {
        String parkingText = hike.isParkingAvailable() ? "Yes" : "No";
        String message = "Please confirm the hike details:\n\n" +
                "Name: " + hike.getName() + "\n" +
                "Location: " + hike.getLocation() + "\n" +
                "Date: " + hike.getDate() + "\n" +
                "Parking: " + parkingText + "\n" +
                "Length: " + hike.getLength() + "\n" +
                "Difficulty: " + hike.getDifficulty() + "\n" +
                "Description: " + hike.getDescription();

        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("Confirm Hike")
                .setMessage(message)
                .setPositiveButton("OK", (dialog, which) -> {
                    if (editingHike != null) {
                        editingHike.setName(hike.getName());
                        editingHike.setLocation(hike.getLocation());
                        editingHike.setDate(hike.getDate());
                        editingHike.setLength(hike.getLength());
                        editingHike.setDifficulty(hike.getDifficulty());
                        editingHike.setDescription(hike.getDescription());
                        editingHike.setParkingAvailable(hike.isParkingAvailable());

                        hikeViewModel.updateHike(editingHike);
                        Toast.makeText(this, "Hike updated", Toast.LENGTH_SHORT).show();
                    } else {
                        hikeViewModel.addHike(hike);
                        Toast.makeText(this, "Hike added", Toast.LENGTH_SHORT).show();
                    }
                    finish();
                })
                .setNegativeButton("Edit", (dialog, which) -> dialog.dismiss())
                .show();
    }
}
