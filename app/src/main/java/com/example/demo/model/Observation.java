package com.example.demo.model;

import java.io.Serializable;

public class Observation implements Serializable {
    private long id;
    private long hikeId;
    private String observation;
    private String timestamp;
    private String comments;

    public Observation() {}

    public Observation(long hikeId, String observation, String timestamp, String comments) {
        this.hikeId = hikeId;
        this.observation = observation;
        this.timestamp = timestamp;
        this.comments = comments;
    }

    public long getId() {
        return id;
    }
    public void setId(long id) {
        this.id = id;
    }

    public long getHikeId() {
        return hikeId;
    }
    public void setHikeId(long hikeId) {
        this.hikeId = hikeId;
    }

    public String getObservation() {
        return observation;
    }
    public void setObservation(String observation) {
        this.observation = observation;
    }

    public String getTimestamp() {
        return timestamp;
    }
    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public String getComments() {
        return comments;
    }
    public void setComments(String comments) {
        this.comments = comments;
    }
}
