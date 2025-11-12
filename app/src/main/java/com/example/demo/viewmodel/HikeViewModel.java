package com.example.demo.viewmodel;

import android.content.Context;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.demo.db.DatabaseHelper;
import com.example.demo.model.Hike;

import java.util.List;

public class HikeViewModel extends ViewModel {
    private DatabaseHelper dbHelper;
    private MutableLiveData<List<Hike>> hikeListLiveData = new MutableLiveData<>();

    public void init(Context context) {
        if (dbHelper == null) {
            dbHelper = new DatabaseHelper(context);
            loadHikes();
        }
    }

    public void loadHikes() {
        if (dbHelper != null) {
            List<Hike> hikes = dbHelper.getAllHikes();
            hikeListLiveData.setValue(hikes);
        }
    }

    public LiveData<List<Hike>> getHikeListLiveData() {
        return hikeListLiveData;
    }

    public long addHike(Hike hike) {
        long id = dbHelper.insertHike(
                hike.getName(),
                hike.getLocation(),
                hike.getDate(),
                hike.getLength(),
                hike.getDifficulty(),
                hike.isParkingAvailable(),
                hike.getDescription()
        );
        loadHikes();
        return id;
    }

    public int updateHike(Hike hike) {
        int result = dbHelper.updateHike(hike);
        loadHikes();
        return result;
    }

    public int deleteHike(long hikeId) {
        int result = dbHelper.deleteHike(hikeId);
        loadHikes();
        return result;
    }

    public LiveData<List<Hike>> searchHikes(String keyword) {
        MutableLiveData<List<Hike>> result = new MutableLiveData<>();
        result.setValue(dbHelper.searchHikesByName(keyword));
        return result;
    }


}
