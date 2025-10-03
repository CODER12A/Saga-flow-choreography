package com.example.order.model;

public class OrderCreatedEvent {
  private String orderId;
  private String productId;
  private int qty;
  private double amount;

  public OrderCreatedEvent() {}
  public OrderCreatedEvent(String orderId, String productId, int qty, double amount) {
    this.orderId = orderId; this.productId = productId; this.qty = qty; this.amount = amount;
  }
  // getters/setters
  public String getOrderId() { return orderId; }
  public void setOrderId(String orderId) { this.orderId = orderId; }
  public String getProductId() { return productId; }
  public void setProductId(String productId) { this.productId = productId; }
  public int getQty() { return qty; }
  public void setQty(int qty) { this.qty = qty; }
  public double getAmount() { return amount; }
  public void setAmount(double amount) { this.amount = amount; }
}
