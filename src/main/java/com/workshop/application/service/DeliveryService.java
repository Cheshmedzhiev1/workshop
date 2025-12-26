package com.workshop.application.service;

import com.workshop.domain.model.Delivery;
import com.workshop.domain.model.DeliveryStatus;
import com.workshop.domain.model.Gift;
import com.workshop.domain.model.GiftStatus;
import com.workshop.domain.port.in.*;
import com.workshop.domain.port.out.DeliveryRepositoryPort;
import com.workshop.domain.port.out.GiftRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class DeliveryService implements CreateDeliveryUseCase, GetDeliveryUseCase,
        UpdateDeliveryStatusUseCase {

    private final DeliveryRepositoryPort deliveryRepository;
    private final GiftRepositoryPort giftRepository;
    private final AtomicLong idGenerator = new AtomicLong(1);

    public DeliveryService(DeliveryRepositoryPort deliveryRepository,
                           GiftRepositoryPort giftRepository) {
        this.deliveryRepository = deliveryRepository;
        this.giftRepository = giftRepository;
    }

    @Override
    public Delivery createDelivery(Delivery delivery) {
        for (Long giftId : delivery.getGiftIds()) {
            Gift gift = giftRepository.findById(giftId)
                    .orElseThrow(() -> new RuntimeException("Gift not found: " + giftId));

            if (gift.getStatus() != GiftStatus.READY && gift.getStatus() != GiftStatus.LOADED) {
                throw new RuntimeException("Gift " + giftId + " must be READY or LOADED");
            }
        }

        for (Long giftId : delivery.getGiftIds()) {
            Gift gift = giftRepository.findById(giftId).get();
            gift.setStatus(GiftStatus.LOADED);
            giftRepository.save(gift);
        }

        delivery.setId(idGenerator.getAndIncrement());
        return deliveryRepository.save(delivery);
    }

    @Override
    public List<Delivery> getAllDeliveries(DeliveryStatus status, String recipientName) {
        return deliveryRepository.findAll().stream()
                .filter(d -> status == null || d.getDeliveryStatus() == status)
                .filter(d -> recipientName == null ||
                        d.getRecipientName().toLowerCase().contains(recipientName.toLowerCase()))
                .toList();
    }

    @Override
    public Delivery updateDeliveryStatus(Long id, DeliveryStatus newStatus) {
        Delivery delivery = deliveryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Delivery not found: " + id));

        delivery.setDeliveryStatus(newStatus);

        if (newStatus == DeliveryStatus.DELIVERED) {
            for (Long giftId : delivery.getGiftIds()) {
                Gift gift = giftRepository.findById(giftId).get();
                gift.setStatus(GiftStatus.DELIVERED);
                giftRepository.save(gift);
            }
        }

        return deliveryRepository.save(delivery);
    }
}