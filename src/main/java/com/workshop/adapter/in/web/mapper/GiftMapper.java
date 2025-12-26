package com.workshop.adapter.in.web.mapper;

import com.workshop.adapter.in.web.dto.GiftRequest;
import com.workshop.adapter.in.web.dto.GiftResponse;
import com.workshop.domain.model.Gift;
import org.springframework.stereotype.Component;

@Component
public class GiftMapper {

    public Gift toDomain(GiftRequest request) {
        Gift gift = new Gift();
        gift.setName(request.getName());
        gift.setCategory(request.getCategory());
        gift.setTargetAge(request.getTargetAge());

        if (request.getStatus() != null) {
            gift.setStatus(request.getStatus());
        }
        if (request.getIsWrapped() != null) {
            gift.setIsWrapped(request.getIsWrapped());
        }

        return gift;
    }

    public GiftResponse toResponse(Gift gift) {
        GiftResponse response = new GiftResponse();
        response.setId(gift.getId());
        response.setName(gift.getName());
        response.setCategory(gift.getCategory());
        response.setTargetAge(gift.getTargetAge());
        response.setIsWrapped(gift.getIsWrapped());
        response.setStatus(gift.getStatus());
        response.setCreatedAt(gift.getCreatedAt());
        return response;
    }
}