package com.workshop.adapter.in.web.dto;

import com.workshop.domain.model.GiftCategory;
import com.workshop.domain.model.GiftStatus;
import jakarta.validation.constraints.*;

public class GiftRequest {

    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 50, message = "Name must be between 2-50 characters")
    private String name;

    @NotNull(message = "Category is required")
    private GiftCategory category;

    @Min(value = 0, message = "Target age must be at least 0")
    @Max(value = 99, message = "Target age must be at most 99")
    private Integer targetAge;

    private GiftStatus status;
    private Boolean isWrapped;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public GiftCategory getCategory() {
        return category;
    }

    public void setCategory(GiftCategory category) {
        this.category = category;
    }

    public Integer getTargetAge() {
        return targetAge;
    }

    public void setTargetAge(Integer targetAge) {
        this.targetAge = targetAge;
    }

    public GiftStatus getStatus() {
        return status;
    }

    public void setStatus(GiftStatus status) {
        this.status = status;
    }

    public Boolean getIsWrapped() {
        return isWrapped;
    }

    public void setIsWrapped(Boolean isWrapped) {
        this.isWrapped = isWrapped;
    }
}