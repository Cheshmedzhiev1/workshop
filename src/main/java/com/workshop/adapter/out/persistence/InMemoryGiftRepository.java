package com.workshop.adapter.out.persistence;

import com.workshop.domain.model.Gift;
import com.workshop.domain.port.out.GiftRepositoryPort;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryGiftRepository implements GiftRepositoryPort {
    private final Map<Long, Gift> storage = new ConcurrentHashMap<>();

    @Override
    public Gift save(Gift gift) {
        storage.put(gift.getId(), gift);
        return gift;
    }

    @Override
    public Optional<Gift> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Gift> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void deleteById(Long id) {
        storage.remove(id);
    }

    @Override
    public boolean existsById(Long id) {
        return storage.containsKey(id);
    }
}