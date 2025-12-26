package com.workshop.domain.port.in;

import com.workshop.domain.model.Delivery;
import com.workshop.domain.model.DeliveryStatus;

import java.util.List;

public interface GetDeliveryUseCase {
    List<Delivery> getAllDeliveries(DeliveryStatus status, String recipientName);
}