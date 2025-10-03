package com.example.order.kafka;

import com.example.order.model.Saga;
import com.example.order.repository.SagaRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

@Component
public class KafkaListeners {

  @Autowired
  private SagaRepository sagaRepository;

  @KafkaListener(topics = {"payment-completed","payment-failed","inventory-reserved","inventory-failed","shipment-scheduled"}, groupId = "order-service-group")
  public void handle(Object message) {
    // message can be a LinkedHashMap; inspect for keys or use trusted packages
    // For simplicity we'll just convert class names by manual checks via toString() → better to check 'orderId' property in production
    try {
      // naive: message has toString we can parse? Safer: save event by inspecting map via reflection if it's LinkedHashMap.
      // To keep this minimal, we will log and update saga status by checking JSON via toString
      String s = message.toString();
      if (s.contains("orderId=") || s.contains("\"orderId\"")) {
        String orderId = extractOrderId(s);
        Saga saga = sagaRepository.findById(orderId).orElse(null);
        if (s.contains("payment-completed") || s.contains("PaymentCompletedEvent") || s.contains("paymentCompleted")) {
          if (saga != null) { saga.setStatus("PAYMENT_COMPLETED"); saga.addEvent("PAYMENT_COMPLETED"); sagaRepository.save(saga); }
        } else if (s.contains("payment-failed") || s.contains("PaymentFailedEvent") || s.contains("paymentFailed")) {
          if (saga != null) { saga.setStatus("PAYMENT_FAILED"); saga.addEvent("PAYMENT_FAILED"); sagaRepository.save(saga); }
        } else if (s.contains("inventory-reserved") || s.contains("InventoryReservedEvent") || s.contains("inventoryReserved")) {
          if (saga != null) { saga.setStatus("INVENTORY_RESERVED"); saga.addEvent("INVENTORY_RESERVED"); sagaRepository.save(saga); }
        } else if (s.contains("inventory-failed") || s.contains("InventoryReservationFailedEvent") || s.contains("inventoryFailed")) {
          if (saga != null) { saga.setStatus("INVENTORY_FAILED"); saga.addEvent("INVENTORY_FAILED"); sagaRepository.save(saga); }
        } else if (s.contains("shipment-scheduled") || s.contains("ShipmentScheduledEvent") || s.contains("shipmentScheduled")) {
          if (saga != null) { saga.setStatus("SHIPMENT_SCHEDULED"); saga.addEvent("SHIPMENT_SCHEDULED"); sagaRepository.save(saga); }
        } else {
          // generic
        }
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  private String extractOrderId(String payload) {
    // crude extraction for demonstration: find orderId=xxx or "orderId":"xxx"
    int idx = payload.indexOf("orderId=");
    if (idx!=-1) {
      int start = idx + "orderId=".length();
      int end = payload.indexOf(',', start);
      if (end==-1) end = payload.length();
      return payload.substring(start,end).replaceAll("[^a-zA-Z0-9\\-]","");
    }
    idx = payload.indexOf("\"orderId\":\"");
    if (idx!=-1) {
      int start = idx + "\"orderId\":\"".length();
      int end = payload.indexOf('"', start);
      if (end!=-1) return payload.substring(start,end);
    }
    return null;
  }
}
