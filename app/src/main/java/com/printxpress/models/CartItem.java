package com.printxpress.models;

public class CartItem {
    private int id;
    private int userId;
    private int productId;
    private int quantity;
    private String customText;
    private String specialInstructions;
    private String artworkUri;
    private Product product; // Transient field for UI display

    public CartItem() {}

    public CartItem(int id, int userId, int productId, int quantity, String customText, String specialInstructions, String artworkUri) {
        this.id = id;
        this.userId = userId;
        this.productId = productId;
        this.quantity = quantity;
        this.customText = customText;
        this.specialInstructions = specialInstructions;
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
    public String getCustomText() { return customText; }
    public void setCustomText(String customText) { this.customText = customText; }
    public String getSpecialInstructions() { return specialInstructions; }
    public void setSpecialInstructions(String specialInstructions) { this.specialInstructions = specialInstructions; }
    
    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
    
    public String getArtworkUri() { return artworkUri; }
    public void setArtworkUri(String artworkUri) { this.artworkUri = artworkUri; }
}
