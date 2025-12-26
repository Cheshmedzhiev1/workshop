package com.workshop.domain.port.in;

import com.workshop.domain.model.Delivery;
import com.workshop.domain.model.DeliveryStatus;

public interface UpdateDeliveryStatusUseCase {
    Delivery updateDeliveryStatus(Long id, DeliveryStatus newStatus);
}