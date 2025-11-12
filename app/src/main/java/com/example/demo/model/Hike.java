package com.example.demo.model;

import java.io.Serializable;

public class Hike implements Serializable {
    private long id;
    private String name;
    private String location;
    private String date;
    private boolean parkingAvailable;
    private String length;
    private String difficulty;
    private String description;

    public Hike() {}

    public Hike(String name, String location, String date, boolean parkingAvailable,
                String length, String difficulty, String description) {
        this.name = name;
        this.location = location;
        this.date = date;
        this.parkingAvailable = parkingAvailable;
        this.length = length;
        this.difficulty = difficulty;
        this.description = description;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public boolean isParkingAvailable() { return parkingAvailable; }
    public void setParkingAvailable(boolean parkingAvailable) { this.parkingAvailable = parkingAvailable; }

    public String getLength() { return length; }
    public void setLength(String length) { this.length = length; }

    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
