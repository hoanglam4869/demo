package com.example.demo.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.demo.model.Hike;
import com.example.demo.model.Observation;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    public static final String DB_NAME = "hikes_db";
    private static final int DB_VERSION = 1;

    public static final String TABLE_HIKES = "hikes";
    public static final String H_COL_ID = "id";
    public static final String H_COL_NAME = "name";
    public static final String H_COL_LOCATION = "location";
    public static final String H_COL_DATE = "date";
    public static final String H_COL_PARKING = "parking";
    public static final String H_COL_LENGTH = "length";
    public static final String H_COL_DIFFICULTY = "difficulty";
    public static final String H_COL_DESCRIPTION = "description";

    public static final String TABLE_OBSERVATIONS = "observations";
    public static final String O_COL_ID = "id";
    public static final String O_COL_HIKE_ID = "hike_id";
    public static final String O_COL_OBSERVATION = "observation";
    public static final String O_COL_TIMESTAMP = "timestamp";
    public static final String O_COL_COMMENTS = "comments";

    private static final String CREATE_TABLE_HIKES =
            "CREATE TABLE " + TABLE_HIKES + " (" +
                    H_COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    H_COL_NAME + " TEXT NOT NULL, " +
                    H_COL_LOCATION + " TEXT NOT NULL, " +
                    H_COL_DATE + " TEXT NOT NULL, " +
                    H_COL_PARKING + " INTEGER NOT NULL, " +
                    H_COL_LENGTH + " TEXT NOT NULL, " +
                    H_COL_DIFFICULTY + " TEXT NOT NULL, " +
                    H_COL_DESCRIPTION + " TEXT" +
                    ");";

    private static final String CREATE_TABLE_OBSERVATIONS =
            "CREATE TABLE " + TABLE_OBSERVATIONS + " (" +
                    O_COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    O_COL_HIKE_ID + " INTEGER NOT NULL, " +
                    O_COL_OBSERVATION + " TEXT NOT NULL, " +
                    O_COL_TIMESTAMP + " TEXT NOT NULL, " +
                    O_COL_COMMENTS + " TEXT, " +
                    "FOREIGN KEY(" + O_COL_HIKE_ID + ") REFERENCES " + TABLE_HIKES + "(" + H_COL_ID + ") ON DELETE CASCADE" +
                    ");";

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_HIKES);
        db.execSQL(CREATE_TABLE_OBSERVATIONS);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_OBSERVATIONS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_HIKES);
        onCreate(db);
    }


    public long insertHike(String name, String location, String date, String length,
                           String difficulty, boolean parking, String description) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(H_COL_NAME, name);
        values.put(H_COL_LOCATION, location);
        values.put(H_COL_DATE, date);
        values.put(H_COL_LENGTH, length);
        values.put(H_COL_DIFFICULTY, difficulty);
        values.put(H_COL_PARKING, parking ? 1 : 0);
        values.put(H_COL_DESCRIPTION, description);
        return db.insert(TABLE_HIKES, null, values);
    }

    public Hike getHikeById(long id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_HIKES, null, H_COL_ID + "=?",
                new String[]{String.valueOf(id)}, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            Hike hike = new Hike();
            hike.setId(cursor.getLong(cursor.getColumnIndexOrThrow(H_COL_ID)));
            hike.setName(cursor.getString(cursor.getColumnIndexOrThrow(H_COL_NAME)));
            hike.setLocation(cursor.getString(cursor.getColumnIndexOrThrow(H_COL_LOCATION)));
            hike.setDate(cursor.getString(cursor.getColumnIndexOrThrow(H_COL_DATE)));
            hike.setParkingAvailable(cursor.getInt(cursor.getColumnIndexOrThrow(H_COL_PARKING)) == 1);
            hike.setLength(cursor.getString(cursor.getColumnIndexOrThrow(H_COL_LENGTH)));
            hike.setDifficulty(cursor.getString(cursor.getColumnIndexOrThrow(H_COL_DIFFICULTY)));
            hike.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(H_COL_DESCRIPTION)));
            cursor.close();
            return hike;
        }
        return null;
    }

    public List<Hike> getAllHikes() {
        List<Hike> hikeList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_HIKES + " ORDER BY " + H_COL_ID + " DESC", null);
        if (cursor.moveToFirst()) {
            do {
                Hike hike = new Hike();
                hike.setId(cursor.getLong(cursor.getColumnIndexOrThrow(H_COL_ID)));
                hike.setName(cursor.getString(cursor.getColumnIndexOrThrow(H_COL_NAME)));
                hike.setLocation(cursor.getString(cursor.getColumnIndexOrThrow(H_COL_LOCATION)));
                hike.setDate(cursor.getString(cursor.getColumnIndexOrThrow(H_COL_DATE)));
                hike.setParkingAvailable(cursor.getInt(cursor.getColumnIndexOrThrow(H_COL_PARKING)) == 1);
                hike.setLength(cursor.getString(cursor.getColumnIndexOrThrow(H_COL_LENGTH)));
                hike.setDifficulty(cursor.getString(cursor.getColumnIndexOrThrow(H_COL_DIFFICULTY)));
                hike.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(H_COL_DESCRIPTION)));
                hikeList.add(hike);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return hikeList;
    }

    public int updateHike(Hike hike) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(H_COL_NAME, hike.getName());
        values.put(H_COL_LOCATION, hike.getLocation());
        values.put(H_COL_DATE, hike.getDate());
        values.put(H_COL_PARKING, hike.isParkingAvailable() ? 1 : 0);
        values.put(H_COL_LENGTH, hike.getLength());
        values.put(H_COL_DIFFICULTY, hike.getDifficulty());
        values.put(H_COL_DESCRIPTION, hike.getDescription());
        return db.update(TABLE_HIKES, values, H_COL_ID + "=?", new String[]{String.valueOf(hike.getId())});
    }

    public int deleteHike(long hikeId) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(TABLE_HIKES, H_COL_ID + "=?", new String[]{String.valueOf(hikeId)});
    }

    public List<Hike> searchHikesByName(String keyword) {
        List<Hike> hikeList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_HIKES,
                null,
                H_COL_NAME + " LIKE ?",
                new String[]{"%" + keyword + "%"},
                null, null,
                H_COL_ID + " DESC");

        if (cursor.moveToFirst()) {
            do {
                Hike hike = new Hike();
                hike.setId(cursor.getLong(cursor.getColumnIndexOrThrow(H_COL_ID)));
                hike.setName(cursor.getString(cursor.getColumnIndexOrThrow(H_COL_NAME)));
                hike.setLocation(cursor.getString(cursor.getColumnIndexOrThrow(H_COL_LOCATION)));
                hike.setDate(cursor.getString(cursor.getColumnIndexOrThrow(H_COL_DATE)));
                hike.setParkingAvailable(cursor.getInt(cursor.getColumnIndexOrThrow(H_COL_PARKING)) == 1);
                hike.setLength(cursor.getString(cursor.getColumnIndexOrThrow(H_COL_LENGTH)));
                hike.setDifficulty(cursor.getString(cursor.getColumnIndexOrThrow(H_COL_DIFFICULTY)));
                hike.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(H_COL_DESCRIPTION)));
                hikeList.add(hike);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return hikeList;
    }


    public long insertObservation(long hikeId, String observation, String timestamp, String comments) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(O_COL_HIKE_ID, hikeId);
        values.put(O_COL_OBSERVATION, observation);
        values.put(O_COL_TIMESTAMP, timestamp);
        values.put(O_COL_COMMENTS, comments);
        return db.insert(TABLE_OBSERVATIONS, null, values);
    }

    public List<Observation> getObservationsByHikeId(long hikeId) {
        List<Observation> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_OBSERVATIONS, null, O_COL_HIKE_ID + "=?",
                new String[]{String.valueOf(hikeId)}, null, null, O_COL_TIMESTAMP + " DESC");
        if (cursor.moveToFirst()) {
            do {
                Observation obs = new Observation();
                obs.setId(cursor.getLong(cursor.getColumnIndexOrThrow(O_COL_ID)));
                obs.setHikeId(cursor.getLong(cursor.getColumnIndexOrThrow(O_COL_HIKE_ID)));
                obs.setObservation(cursor.getString(cursor.getColumnIndexOrThrow(O_COL_OBSERVATION)));
                obs.setTimestamp(cursor.getString(cursor.getColumnIndexOrThrow(O_COL_TIMESTAMP)));
                obs.setComments(cursor.getString(cursor.getColumnIndexOrThrow(O_COL_COMMENTS)));
                list.add(obs);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    public Observation getObservationById(long id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_OBSERVATIONS, null, O_COL_ID + "=?",
                new String[]{String.valueOf(id)}, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            Observation obs = new Observation();
            obs.setId(cursor.getLong(cursor.getColumnIndexOrThrow(O_COL_ID)));
            obs.setHikeId(cursor.getLong(cursor.getColumnIndexOrThrow(O_COL_HIKE_ID)));
            obs.setObservation(cursor.getString(cursor.getColumnIndexOrThrow(O_COL_OBSERVATION)));
            obs.setTimestamp(cursor.getString(cursor.getColumnIndexOrThrow(O_COL_TIMESTAMP)));
            obs.setComments(cursor.getString(cursor.getColumnIndexOrThrow(O_COL_COMMENTS)));
            cursor.close();
            return obs;
        }
        return null;
    }

    public int updateObservation(Observation obs) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(O_COL_OBSERVATION, obs.getObservation());
        values.put(O_COL_TIMESTAMP, obs.getTimestamp());
        values.put(O_COL_COMMENTS, obs.getComments());
        return db.update(TABLE_OBSERVATIONS, values, O_COL_ID + "=?", new String[]{String.valueOf(obs.getId())});
    }

    public int deleteObservation(long id) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(TABLE_OBSERVATIONS, O_COL_ID + "=?", new String[]{String.valueOf(id)});
    }
}
