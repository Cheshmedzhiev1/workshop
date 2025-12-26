package com.workshop.adapter.in.web;

import com.workshop.adapter.in.web.dto.DeliveryRequest;
import com.workshop.adapter.in.web.dto.DeliveryResponse;
import com.workshop.adapter.in.web.mapper.DeliveryMapper;
import com.workshop.domain.model.Delivery;
import com.workshop.domain.model.DeliveryStatus;
import com.workshop.domain.port.in.*;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/deliveries")
public class DeliveryController {

    private final CreateDeliveryUseCase createDeliveryUseCase;
    private final GetDeliveryUseCase getDeliveryUseCase;
    private final UpdateDeliveryStatusUseCase updateDeliveryStatusUseCase;
    private final DeliveryMapper mapper;

    public DeliveryController(CreateDeliveryUseCase createDeliveryUseCase,
                              GetDeliveryUseCase getDeliveryUseCase,
                              UpdateDeliveryStatusUseCase updateDeliveryStatusUseCase,
                              DeliveryMapper mapper) {
        this.createDeliveryUseCase = createDeliveryUseCase;
        this.getDeliveryUseCase = getDeliveryUseCase;
        this.updateDeliveryStatusUseCase = updateDeliveryStatusUseCase;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<DeliveryResponse> createDelivery(@Valid @RequestBody DeliveryRequest request) {
        Delivery delivery = mapper.toDomain(request);
        Delivery created = createDeliveryUseCase.createDelivery(delivery);
        return new ResponseEntity<>(mapper.toResponse(created), HttpStatus.CREATED);
    }

    @GetMapping
    public List<DeliveryResponse> getAllDeliveries(
            @RequestParam(required = false) DeliveryStatus status,
            @RequestParam(required = false) String recipientName) {
        return getDeliveryUseCase.getAllDeliveries(status, recipientName)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @PatchMapping("/{id}/status")
    public DeliveryResponse updateStatus(@PathVariable Long id,
                                         @RequestBody Map<String, String> body) {
        DeliveryStatus newStatus = DeliveryStatus.valueOf(body.get("deliveryStatus"));
        return mapper.toResponse(updateDeliveryStatusUseCase.updateDeliveryStatus(id, newStatus));
    }
}