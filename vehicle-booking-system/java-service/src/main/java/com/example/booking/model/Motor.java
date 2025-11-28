package com.example.booking.model;

public class Motor extends Vehicle {
    private String engineType;
    private int cc;

    public Motor(String licensePlate, String brand, String model, String color, String engineType, int cc) {
        super(licensePlate, brand, model, color);
        this.engineType = engineType;
        this.cc = cc;
    }

    public String getEngineType() {
        return engineType;
    }

    public void setEngineType(String engineType) {
        this.engineType = engineType;
    }

    public int getCc() {
        return cc;
    }

    public void setCc(int cc) {
        this.cc = cc;
    }

    @Override
    public String toString() {
        return "Motor{" +
                "engineType='" + engineType + '\'' +
                ", cc=" + cc +
                ", licensePlate='" + getLicensePlate() + '\'' +
                ", brand='" + getBrand() + '\'' +
                ", model='" + getModel() + '\'' +
                ", color='" + getColor() + '\'' +
                '}';
    }
}