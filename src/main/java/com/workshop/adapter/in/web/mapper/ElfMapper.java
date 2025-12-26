package com.workshop.adapter.in.web.mapper;

import com.workshop.adapter.in.web.dto.ElfRequest;
import com.workshop.adapter.in.web.dto.ElfResponse;
import com.workshop.domain.model.Elf;
import org.springframework.stereotype.Component;

@Component
public class ElfMapper {

    public Elf toDomain(ElfRequest request) {
        Elf elf = new Elf();
        elf.setName(request.getName());
        elf.setSkillLevel(request.getSkillLevel());
        return elf;
    }

    public ElfResponse toResponse(Elf elf) {
        ElfResponse response = new ElfResponse();
        response.setId(elf.getId());
        response.setName(elf.getName());
        response.setSkillLevel(elf.getSkillLevel());
        response.setAssignedGiftIds(elf.getAssignedGiftIds());
        return response;
    }
}