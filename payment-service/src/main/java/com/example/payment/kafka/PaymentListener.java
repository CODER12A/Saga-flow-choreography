package com.example.payment.kafka;

import com.example.payment.model.OrderCreatedEvent;
import com.example.payment.model.PaymentResultEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class PaymentListener {

    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    @KafkaListener(
        topics = "order-created",
        groupId = "payment-service-group",
        containerFactory = "kafkaListenerContainerFactory"
    )
    public void handle(OrderCreatedEvent event) {
        try {
            // simulate payment success/failure
            boolean success = Math.random() > 0.2; // 80% success
            if (success) {
                PaymentResultEvent pe = new PaymentResultEvent(event.getOrderId(), true, null);
                kafkaTemplate.send("payment-completed", event.getOrderId(), pe);
                System.out.println("Payment completed for order: " + event.getOrderId());
            } else {
                PaymentResultEvent pe = new PaymentResultEvent(event.getOrderId(), false, "insufficient-funds");
                kafkaTemplate.send("payment-failed", event.getOrderId(), pe);
                System.out.println("Payment failed for order: " + event.getOrderId());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
