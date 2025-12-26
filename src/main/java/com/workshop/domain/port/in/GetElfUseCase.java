package com.workshop.domain.port.in;

import com.workshop.domain.model.Elf;

import java.util.List;

public interface GetElfUseCase {
    Elf getElfById(Long id);
    List<Elf> getAllElves();
}