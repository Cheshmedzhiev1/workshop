package com.workshop.adapter.in.web.dto;

import com.workshop.domain.model.SkillLevel;
import jakarta.validation.constraints.*;

public class ElfRequest {

    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 40, message = "Name must be between 2-40 characters")
    private String name;

    @NotNull(message = "Skill level is required")
    private SkillLevel skillLevel;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public SkillLevel getSkillLevel() {
        return skillLevel;
    }

    public void setSkillLevel(SkillLevel skillLevel) {
        this.skillLevel = skillLevel;
    }
}