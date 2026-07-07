package com.printxpress.models;

public class Order {
    private int id;
    private int userId;
    private double totalPrice;
    private String status;
    private String address;
    private String deliveryType;
    private String orderDate;
    
    // In a real app we might have a separate OrderItems table, but for simplicity based on the request:
    // "Orders: order_id, user_id, product_id, quantity, total_price, status, address, delivery_type, order_date"
    // Wait, the request has product_id and quantity inside Orders table. If a cart has multiple items, this structure implies one product per order, OR we should have an OrderItems table. 
    // Since the assignment specifies EXACTLY those columns for Orders, we might need to store multiple orders per checkout OR just a comma-separated list of product IDs.
    // Let's create an OrderItems list conceptually, but map it to what they asked. If they want EXACTLY these columns in "Orders", one row = one ordered product. We'll follow their schema exactly.
    
    private int productId;
    private int quantity;
    private String artworkUri;

    public Order() {}

    public Order(int id, int userId, int productId, int quantity, double totalPrice, String status, String address, String deliveryType, String orderDate, String artworkUri) {
        this.id = id;
        this.userId = userId;
        this.productId = productId;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
        this.status = status;
        this.address = address;
        this.deliveryType = deliveryType;
        this.orderDate = orderDate;
        this.artworkUri = artworkUri;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getDeliveryType() { return deliveryType; }
    public void setDeliveryType(String deliveryType) { this.deliveryType = deliveryType; }
    public String getOrderDate() { return orderDate; }
    public void setOrderDate(String orderDate) { this.orderDate = orderDate; }
    public String getArtworkUri() { return artworkUri; }
    public void setArtworkUri(String artworkUri) { this.artworkUri = artworkUri; }
}
