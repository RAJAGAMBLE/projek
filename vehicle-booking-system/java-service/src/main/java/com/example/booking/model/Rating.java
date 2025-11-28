package com.example.booking.model;

public class Rating {
    private int id;
    private int customerId;
    private int driverId;
    private int ratingValue;
    private String comments;

    public Rating() {
    }

    public Rating(int id, int customerId, int driverId, int ratingValue, String comments) {
        this.id = id;
        this.customerId = customerId;
        this.driverId = driverId;
        this.ratingValue = ratingValue;
        this.comments = comments;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getDriverId() {
        return driverId;
    }

    public void setDriverId(int driverId) {
        this.driverId = driverId;
    }

    public int getRatingValue() {
        return ratingValue;
    }

    public void setRatingValue(int ratingValue) {
        this.ratingValue = ratingValue;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }
}