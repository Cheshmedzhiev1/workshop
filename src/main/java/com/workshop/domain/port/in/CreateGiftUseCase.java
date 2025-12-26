package com.workshop.domain.port.in;

import com.workshop.domain.model.Gift;

public interface CreateGiftUseCase {
    Gift createGift(Gift gift);
}