package com.example.order.model;

public class Order {
  private String id;
  private String productId;
  private int qty;
  private double price;

  public Order() {}
  public Order(String id, String productId, int qty, double price) {
    this.id = id; this.productId = productId; this.qty = qty; this.price = price;
  }
  public String getId() { return id; }
  public void setId(String id) { this.id = id; }
  public String getProductId() { return productId; }
  public void setProductId(String productId) { this.productId = productId; }
  public int getQty() { return qty; }
  public void setQty(int qty) { this.qty = qty; }
  public double getPrice() { return price; }
  public void setPrice(double price) { this.price = price; }
}
