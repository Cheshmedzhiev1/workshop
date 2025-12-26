package com.workshop.domain.port.in;

import com.workshop.domain.model.Gift;
import com.workshop.domain.model.GiftCategory;
import com.workshop.domain.model.GiftStatus;

import java.util.List;

public interface GetGiftUseCase {
    Gift getGiftById(Long id);
    List<Gift> getAllGifts(GiftStatus status, GiftCategory category, Boolean wrapped);
}