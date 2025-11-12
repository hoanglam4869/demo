package com.example.demo.viewmodel;

import android.content.Context;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.demo.db.DatabaseHelper;
import com.example.demo.model.Observation;

import java.util.List;

public class ObservationViewModel extends ViewModel {
    private DatabaseHelper dbHelper;
    private MutableLiveData<List<Observation>> observationList = new MutableLiveData<>();

    public void init(Context context) {
        if (dbHelper == null) {
            dbHelper = new DatabaseHelper(context);
        }
    }

    public LiveData<List<Observation>> getObservations(long hikeId) {
        List<Observation> list = dbHelper.getObservationsByHikeId(hikeId);
        observationList.setValue(list);
        return observationList;
    }

    public void addObservation(Observation obs) {
        dbHelper.insertObservation(obs.getHikeId(), obs.getObservation(), obs.getTimestamp(), obs.getComments());
        refresh(obs.getHikeId());
    }

    public void updateObservation(Observation obs) {
        dbHelper.updateObservation(obs);
        refresh(obs.getHikeId());
    }

    public void deleteObservation(Observation obs) {
        dbHelper.deleteObservation(obs.getId());
        refresh(obs.getHikeId());
    }

    private void refresh(long hikeId) {
        List<Observation> list = dbHelper.getObservationsByHikeId(hikeId);
        observationList.setValue(list);
    }
}
