package com.order;

public class OrderItem {

    private String product;
    private int qty;
    private double price;

    // ✅ No-argument constructor (required for Spring XML)
    public OrderItem() {
    }

    // Setters
    public void setProduct(String product) {
        this.product = product;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Getters
    public String getProduct() {
        return product;
    }

    public int getQty() {
        return qty;
    }

    public double getPrice() {
        return price;
    }

    // Business logic method
    public double lineTotal() {
        return qty * price;
    }

    // Optional but useful for output/debugging
    @Override
    public String toString() {
        return "OrderItem [product=" + product +
               ", qty=" + qty +
               ", price=" + price +
               ", lineTotal=" + lineTotal() + "]";
    }
}
