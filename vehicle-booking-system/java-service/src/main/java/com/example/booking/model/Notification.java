package com.example.booking.model;

public class Notification {
    private String id;
    private String message;
    private String recipientId;
    private boolean isRead;

    public Notification(String id, String message, String recipientId) {
        this.id = id;
        this.message = message;
        this.recipientId = recipientId;
        this.isRead = false;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getRecipientId() {
        return recipientId;
    }

    public void setRecipientId(String recipientId) {
        this.recipientId = recipientId;
    }

    public boolean isRead() {
        return isRead;
    }

    public void markAsRead() {
        this.isRead = true;
    }
}