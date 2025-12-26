package com.workshop.adapter.in.web;

import com.workshop.adapter.in.web.dto.ElfRequest;
import com.workshop.adapter.in.web.dto.ElfResponse;
import com.workshop.adapter.in.web.mapper.ElfMapper;
import com.workshop.domain.model.Elf;
import com.workshop.domain.port.in.*;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/elves")
public class ElfController {

    private final CreateElfUseCase createElfUseCase;
    private final GetElfUseCase getElfUseCase;
    private final AssignGiftToElfUseCase assignGiftToElfUseCase;
    private final DeleteElfUseCase deleteElfUseCase;
    private final ElfMapper mapper;

    public ElfController(CreateElfUseCase createElfUseCase,
                         GetElfUseCase getElfUseCase,
                         AssignGiftToElfUseCase assignGiftToElfUseCase,
                         DeleteElfUseCase deleteElfUseCase,
                         ElfMapper mapper) {
        this.createElfUseCase = createElfUseCase;
        this.getElfUseCase = getElfUseCase;
        this.assignGiftToElfUseCase = assignGiftToElfUseCase;
        this.deleteElfUseCase = deleteElfUseCase;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<ElfResponse> createElf(@Valid @RequestBody ElfRequest request) {
        Elf elf = mapper.toDomain(request);
        Elf created = createElfUseCase.createElf(elf);
        return new ResponseEntity<>(mapper.toResponse(created), HttpStatus.CREATED);
    }

    @GetMapping
    public List<ElfResponse> getAllElves() {
        return getElfUseCase.getAllElves()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public ElfResponse getElfById(@PathVariable Long id) {
        return mapper.toResponse(getElfUseCase.getElfById(id));
    }

    @PostMapping("/{elfId}/assign/{giftId}")
    public ElfResponse assignGift(@PathVariable Long elfId, @PathVariable Long giftId) {
        return mapper.toResponse(assignGiftToElfUseCase.assignGiftToElf(elfId, giftId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteElf(@PathVariable Long id) {
        deleteElfUseCase.deleteElf(id);
        return ResponseEntity.noContent().build();
    }
}