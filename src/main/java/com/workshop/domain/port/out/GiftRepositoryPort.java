package com.workshop.domain.port.out;

import com.workshop.domain.model.Gift;

import java.util.List;
import java.util.Optional;

public interface GiftRepositoryPort {
    Gift save(Gift gift);
    Optional<Gift> findById(Long id);
    List<Gift> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
}