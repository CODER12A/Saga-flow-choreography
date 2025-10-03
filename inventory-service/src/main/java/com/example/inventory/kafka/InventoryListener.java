package com.example.inventory.kafka;

import com.example.inventory.model.PaymentResultEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class InventoryListener {

    @KafkaListener(
        topics = "payment-completed",
        groupId = "inventory-service-group",
        containerFactory = "kafkaListenerContainerFactory"
    )
    public void handlePaymentCompleted(PaymentResultEvent event) {
        System.out.println("Inventory Service received payment result for order: " 
            + event.getOrderId() + ", success=" + event.isSuccess());

        // example: reserve inventory if payment succeeded
        if(event.isSuccess()) {
            System.out.println("Reserving inventory for order: " + event.getOrderId());
            // call your inventory reserve logic here
        } else {
            System.out.println("Payment failed, skipping inventory reservation for order: " + event.getOrderId());
        }
    }
}
