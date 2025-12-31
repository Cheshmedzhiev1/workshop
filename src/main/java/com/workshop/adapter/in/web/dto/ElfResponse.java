package com.workshop.adapter.in.web.dto;

import com.workshop.domain.model.SkillLevel;

import java.util.List;

public class ElfResponse {
    private Long id;
    private String name;
    private SkillLevel skillLevel;
    private List<Long> assignedGiftIds;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public List<Long> getAssignedGiftIds() {
        return assignedGiftIds;
    }

    public void setAssignedGiftIds(List<Long> assignedGiftIds) {
        this.assignedGiftIds = assignedGiftIds;
    }
}