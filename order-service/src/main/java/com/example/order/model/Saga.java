package com.example.order.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.ArrayList;
import java.util.List;
import java.time.Instant;

@Document(collection = "sagas")
public class Saga {
  @Id
  private String id; // orderId
  private String status;
  private List<String> events = new ArrayList<>();
  private Instant createdAt;

  public Saga() {}
  public Saga(String id, String status) {
    this.id = id; this.status = status; this.createdAt = Instant.now();
  }
  // getters/setters
  public String getId() { return id; }
  public void setId(String id) { this.id = id; }
  public String getStatus() { return status; }
  public void setStatus(String status) { this.status = status; }
  public List<String> getEvents() { return events; }
  public void setEvents(List<String> events) { this.events = events; }
  public Instant getCreatedAt() { return createdAt; }
  public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
  public void addEvent(String e) { this.events.add(e); }
}
