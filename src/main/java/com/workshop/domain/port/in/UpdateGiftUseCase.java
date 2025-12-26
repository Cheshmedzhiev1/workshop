package com.workshop.domain.port.in;

import com.workshop.domain.model.Gift;

public interface UpdateGiftUseCase {
    Gift updateGift(Long id, Gift gift);
    Gift wrapGift(Long id);
}