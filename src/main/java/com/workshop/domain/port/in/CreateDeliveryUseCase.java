package com.workshop.domain.port.in;

import com.workshop.domain.model.Delivery;

public interface CreateDeliveryUseCase {
    Delivery createDelivery(Delivery delivery);
}