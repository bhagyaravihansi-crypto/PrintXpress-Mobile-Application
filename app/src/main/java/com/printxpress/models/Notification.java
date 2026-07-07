package com.printxpress.models;

public class Notification {
    private int id;
    private int userId;
    private String title;
    private String message;
    private String date;

    public Notification() {}

    public Notification(int id, int userId, String title, String message, String date) {
        this.id = id;
        this.userId = userId;
        this.title = title;
        this.message = message;
        this.date = date;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
}
