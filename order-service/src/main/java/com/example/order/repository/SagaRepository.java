package com.example.order.repository;

import com.example.order.model.Saga;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface SagaRepository extends MongoRepository<Saga, String> {}
