package com.example.booking.model;

public class Promo {
    private String code;
    private double discountPercentage;
    private String expirationDate;

    public Promo(String code, double discountPercentage, String expirationDate) {
        this.code = code;
        this.discountPercentage = discountPercentage;
        this.expirationDate = expirationDate;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public double getDiscountPercentage() {
        return discountPercentage;
    }

    public void setDiscountPercentage(double discountPercentage) {
        this.discountPercentage = discountPercentage;
    }

    public String getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(String expirationDate) {
        this.expirationDate = expirationDate;
    }

    @Override
    public String toString() {
        return "Promo{" +
                "code='" + code + '\'' +
                ", discountPercentage=" + discountPercentage +
                ", expirationDate='" + expirationDate + '\'' +
                '}';
    }
}