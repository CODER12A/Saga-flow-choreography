package com.example.payment.model;
public class OrderCreatedEvent {
  private String orderId;
  private String productId;
  private int qty;
  private double amount;
  public OrderCreatedEvent() {}
  public String getOrderId(){return orderId;}
  public void setOrderId(String orderId){this.orderId=orderId;}
  public String getProductId(){return productId;}
  public void setProductId(String productId){this.productId=productId;}
  public int getQty(){return qty;}
  public void setQty(int qty){this.qty=qty;}
  public double getAmount(){return amount;}
  public void setAmount(double amount){this.amount = amount;}
}
