package com.workshop.domain.port.out;

import com.workshop.domain.model.Elf;

import java.util.List;
import java.util.Optional;

public interface ElfRepositoryPort {
    Elf save(Elf elf);
    Optional<Elf> findById(Long id);
    List<Elf> findAll();
    void deleteById(Long id);
}