package com.workshop.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Elf {
    private Long id;
    private String name;
    private SkillLevel skillLevel;
    private List<Long> assignedGiftIds;

    public Elf() {
        this.assignedGiftIds = new ArrayList<>();
    }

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

    public void assignGift(Long giftId) {
        if (!this.assignedGiftIds.contains(giftId)) {
            this.assignedGiftIds.add(giftId);
        }
    }
}