package com.workshop.adapter.in.web;

import com.workshop.adapter.in.web.dto.GiftRequest;
import com.workshop.adapter.in.web.dto.GiftResponse;
import com.workshop.adapter.in.web.mapper.GiftMapper;
import com.workshop.domain.model.Gift;
import com.workshop.domain.model.GiftCategory;
import com.workshop.domain.model.GiftStatus;
import com.workshop.domain.port.in.*;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gifts")
public class GiftController {

    private final CreateGiftUseCase createGiftUseCase;
    private final GetGiftUseCase getGiftUseCase;
    private final UpdateGiftUseCase updateGiftUseCase;
    private final DeleteGiftUseCase deleteGiftUseCase;
    private final GiftMapper mapper;

    public GiftController(CreateGiftUseCase createGiftUseCase,
                          GetGiftUseCase getGiftUseCase,
                          UpdateGiftUseCase updateGiftUseCase,
                          DeleteGiftUseCase deleteGiftUseCase,
                          GiftMapper mapper) {
        this.createGiftUseCase = createGiftUseCase;
        this.getGiftUseCase = getGiftUseCase;
        this.updateGiftUseCase = updateGiftUseCase;
        this.deleteGiftUseCase = deleteGiftUseCase;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<GiftResponse> createGift(@Valid @RequestBody GiftRequest request) {
        Gift gift = mapper.toDomain(request);
        Gift created = createGiftUseCase.createGift(gift);
        return new ResponseEntity<>(mapper.toResponse(created), HttpStatus.CREATED);
    }

    @GetMapping
    public List<GiftResponse> getAllGifts(
            @RequestParam(required = false) GiftStatus status,
            @RequestParam(required = false) GiftCategory category,
            @RequestParam(required = false) Boolean wrapped) {
        return getGiftUseCase.getAllGifts(status, category, wrapped)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public GiftResponse getGiftById(@PathVariable Long id) {
        return mapper.toResponse(getGiftUseCase.getGiftById(id));
    }

    @PutMapping("/{id}")
    public GiftResponse updateGift(@PathVariable Long id, @Valid @RequestBody GiftRequest request) {
        Gift gift = mapper.toDomain(request);
        return mapper.toResponse(updateGiftUseCase.updateGift(id, gift));
    }

    @PatchMapping("/{id}/wrap")
    public GiftResponse wrapGift(@PathVariable Long id) {
        return mapper.toResponse(updateGiftUseCase.wrapGift(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGift(@PathVariable Long id) {
        deleteGiftUseCase.deleteGift(id);
        return ResponseEntity.noContent().build();
    }
}