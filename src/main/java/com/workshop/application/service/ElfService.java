package com.workshop.application.service;

import com.workshop.domain.model.Elf;
import com.workshop.domain.model.Gift;
import com.workshop.domain.model.GiftStatus;
import com.workshop.domain.port.in.*;
import com.workshop.domain.port.out.ElfRepositoryPort;
import com.workshop.domain.port.out.GiftRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ElfService implements CreateElfUseCase, GetElfUseCase,
        AssignGiftToElfUseCase, DeleteElfUseCase {

    private final ElfRepositoryPort elfRepository;
    private final GiftRepositoryPort giftRepository;
    private final AtomicLong idGenerator = new AtomicLong(1);

    public ElfService(ElfRepositoryPort elfRepository, GiftRepositoryPort giftRepository) {
        this.elfRepository = elfRepository;
        this.giftRepository = giftRepository;
    }

    @Override
    public Elf createElf(Elf elf) {
        elf.setId(idGenerator.getAndIncrement());
        return elfRepository.save(elf);
    }

    @Override
    public Elf getElfById(Long id) {
        return elfRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Elf not found: " + id));
    }

    @Override
    public List<Elf> getAllElves() {
        return elfRepository.findAll();
    }

    @Override
    public Elf assignGiftToElf(Long elfId, Long giftId) {
        Elf elf = getElfById(elfId);
        Gift gift = giftRepository.findById(giftId)
                .orElseThrow(() -> new RuntimeException("Gift not found: " + giftId));

        if (gift.getStatus() == GiftStatus.DELIVERED) {
            throw new RuntimeException("Cannot assign delivered gift");
        }

        elf.assignGift(giftId);
        return elfRepository.save(elf);
    }

    @Override
    public void deleteElf(Long id) {
        elfRepository.deleteById(id);
    }
}