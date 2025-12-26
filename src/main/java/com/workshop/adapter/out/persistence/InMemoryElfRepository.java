package com.workshop.adapter.out.persistence;

import com.workshop.domain.model.Elf;
import com.workshop.domain.port.out.ElfRepositoryPort;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryElfRepository implements ElfRepositoryPort {
    private final Map<Long, Elf> storage = new ConcurrentHashMap<>();

    @Override
    public Elf save(Elf elf) {
        storage.put(elf.getId(), elf);
        return elf;
    }

    @Override
    public Optional<Elf> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Elf> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void deleteById(Long id) {
        storage.remove(id);
    }
}