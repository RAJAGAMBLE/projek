package com.example.booking.model;

public class Driver {
    private String id;
    private String name;
    private String licenseNumber;
    private String vehicleId;
    private double rating;

    public Driver(String id, String name, String licenseNumber, String vehicleId, double rating) {
        this.id = id;
        this.name = name;
        this.licenseNumber = licenseNumber;
        this.vehicleId = vehicleId;
        this.rating = rating;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(String vehicleId) {
        this.vehicleId = vehicleId;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }
}