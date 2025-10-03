package com.example.shipping.model;

public class ShipmentCreatedEvent {
    private String orderId;
    private String shipmentId;
    private String status; // e.g., "CREATED"

    public ShipmentCreatedEvent() {}

    public ShipmentCreatedEvent(String orderId, String shipmentId, String status) {
        this.orderId = orderId;
        this.shipmentId = shipmentId;
        this.status = status;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getShipmentId() {
        return shipmentId;
    }

    public void setShipmentId(String shipmentId) {
        this.shipmentId = shipmentId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
