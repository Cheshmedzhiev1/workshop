package com.workshop.application.service;

import com.workshop.domain.model.Gift;
import com.workshop.domain.model.GiftCategory;
import com.workshop.domain.model.GiftStatus;
import com.workshop.domain.port.in.*;
import com.workshop.domain.port.out.GiftRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Stream;

@Service
public class GiftService implements CreateGiftUseCase, GetGiftUseCase,
        UpdateGiftUseCase, DeleteGiftUseCase {

    private final GiftRepositoryPort giftRepository;
    private final AtomicLong idGenerator = new AtomicLong(1);

    public GiftService(GiftRepositoryPort giftRepository) {
        this.giftRepository = giftRepository;
    }

    @Override
    public Gift createGift(Gift gift) {
        gift.setId(idGenerator.getAndIncrement());
        return giftRepository.save(gift);
    }

    @Override
    public Gift getGiftById(Long id) {
        return giftRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Gift not found: " + id));
    }

    @Override
    public List<Gift> getAllGifts(GiftStatus status, GiftCategory category, Boolean wrapped) {
        Stream<Gift> stream = giftRepository.findAll().stream();

        if (status != null) {
            stream = stream.filter(g -> g.getStatus() == status);
        }
        if (category != null) {
            stream = stream.filter(g -> g.getCategory() == category);
        }
        if (wrapped != null) {
            stream = stream.filter(g -> g.getIsWrapped().equals(wrapped));
        }

        return stream.toList();
    }

    @Override
    public Gift updateGift(Long id, Gift updatedGift) {
        Gift existing = getGiftById(id);
        existing.setName(updatedGift.getName());
        existing.setCategory(updatedGift.getCategory());
        existing.setTargetAge(updatedGift.getTargetAge());
        existing.setStatus(updatedGift.getStatus());
        return giftRepository.save(existing);
    }

    @Override
    public Gift wrapGift(Long id) {
        Gift gift = getGiftById(id);
        gift.wrap();
        return giftRepository.save(gift);
    }

    @Override
    public void deleteGift(Long id) {
        if (!giftRepository.existsById(id)) {
            throw new RuntimeException("Gift not found: " + id);
        }
        giftRepository.deleteById(id);
    }
}