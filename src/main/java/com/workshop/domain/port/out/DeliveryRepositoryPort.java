package com.workshop.domain.port.out;

import com.workshop.domain.model.Delivery;

import java.util.List;
import java.util.Optional;

public interface DeliveryRepositoryPort {
    Delivery save(Delivery delivery);
    Optional<Delivery> findById(Long id);
    List<Delivery> findAll();
}