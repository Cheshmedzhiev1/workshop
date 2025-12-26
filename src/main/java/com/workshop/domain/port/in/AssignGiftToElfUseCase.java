package com.workshop.domain.port.in;

import com.workshop.domain.model.Elf;

public interface AssignGiftToElfUseCase {
    Elf assignGiftToElf(Long elfId, Long giftId);
}