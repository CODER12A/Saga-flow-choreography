package com.example.order.controller;

import com.example.order.model.Order;
import com.example.order.model.OrderCreatedEvent;
import com.example.order.model.Saga;
import com.example.order.repository.SagaRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import java.util.UUID;

@RestController
@RequestMapping("/orders")
public class OrderController {

  @Autowired
  private KafkaTemplate<String, Object> kafkaTemplate;

  @Autowired
  private SagaRepository sagaRepository;

  @PostMapping
  public String createOrder(@RequestBody Order order) {
    // generate order id
    String orderId = UUID.randomUUID().toString();
    order.setId(orderId);

    // store saga doc
    Saga saga = new Saga(orderId, "ORDER_CREATED");
    saga.addEvent("ORDER_CREATED");
    sagaRepository.save(saga);

    // emit OrderCreated
    OrderCreatedEvent event = new OrderCreatedEvent(orderId, order.getProductId(), order.getQty(), order.getPrice());
    kafkaTemplate.send("order-created", orderId, event);

    return orderId;
  }
}
