package com.workshop.adapter.in.web.mapper;

import com.workshop.adapter.in.web.dto.DeliveryRequest;
import com.workshop.adapter.in.web.dto.DeliveryResponse;
import com.workshop.domain.model.Delivery;
import org.springframework.stereotype.Component;

@Component
public class DeliveryMapper {

    public Delivery toDomain(DeliveryRequest request) {
        Delivery delivery = new Delivery();
        delivery.setAddress(request.getAddress());
        delivery.setRecipientName(request.getRecipientName());
        delivery.setGiftIds(request.getGiftIds());
        delivery.setEstimatedArrival(request.getEstimatedArrival());
        return delivery;
    }

    public DeliveryResponse toResponse(Delivery delivery) {
        DeliveryResponse response = new DeliveryResponse();
        response.setId(delivery.getId());
        response.setAddress(delivery.getAddress());
        response.setRecipientName(delivery.getRecipientName());
        response.setGiftIds(delivery.getGiftIds());
        response.setDeliveryStatus(delivery.getDeliveryStatus());
        response.setEstimatedArrival(delivery.getEstimatedArrival());
        return response;
    }
}