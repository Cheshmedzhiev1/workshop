package com.workshop.adapter.out.persistence;

import com.workshop.domain.model.Delivery;
import com.workshop.domain.port.out.DeliveryRepositoryPort;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryDeliveryRepository implements DeliveryRepositoryPort {
    private final Map<Long, Delivery> storage = new ConcurrentHashMap<>();

    @Override
    public Delivery save(Delivery delivery) {
        storage.put(delivery.getId(), delivery);
        return delivery;
    }

    @Override
    public Optional<Delivery> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Delivery> findAll() {
        return new ArrayList<>(storage.values());
    }
}