package com.printxpress.models;

public class Address {
    private int id;
    private int userId;
    private String addressText;

    public Address() {}

    public Address(int id, int userId, String addressText) {
        this.id = id;
        this.userId = userId;
        this.addressText = addressText;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getAddressText() { return addressText; }
    public void setAddressText(String addressText) { this.addressText = addressText; }
    
    @Override
    public String toString() {
        return addressText;
    }
}
