package com.example.shipping.kafka;

import com.example.shipping.model.InventoryReservedEvent;
import com.example.shipping.model.ShipmentCreatedEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class ShippingListener {

    @Autowired
    private KafkaTemplate<String, ShipmentCreatedEvent> kafkaTemplate;

    @KafkaListener(
            topics = "inventory-reserved",
            groupId = "shipping-service-group",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void handleInventoryReserved(InventoryReservedEvent event) {
        System.out.println("Shipping Service received inventory result for order: " + event.getOrderId());

        if (event.isSuccess()) {
            String shipmentId = UUID.randomUUID().toString();
            System.out.println("Creating shipment for order: " + event.getOrderId() + ", shipmentId: " + shipmentId);

            ShipmentCreatedEvent shipmentEvent = new ShipmentCreatedEvent(
                    event.getOrderId(),
                    shipmentId,
                    "CREATED"
            );

            kafkaTemplate.send("shipment-created", event.getOrderId(), shipmentEvent);
        } else {
            System.out.println("Cannot ship order " + event.getOrderId() + ", reason: " + event.getReason());
        }
    }
}
