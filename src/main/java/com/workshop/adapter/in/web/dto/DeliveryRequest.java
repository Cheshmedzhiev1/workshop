package com.workshop.adapter.in.web.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDateTime;
import java.util.List;

public class DeliveryRequest {

    @NotBlank(message = "Address is required")
    @Size(min = 5, max = 120, message = "Address must be between 5-120 characters")
    private String address;

    @NotBlank(message = "Recipient name is required")
    private String recipientName;

    @NotEmpty(message = "Gift IDs list cannot be empty")
    private List<Long> giftIds;

    private LocalDateTime estimatedArrival;

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getRecipientName() {
        return recipientName;
    }

    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }

    public List<Long> getGiftIds() {
        return giftIds;
    }

    public void setGiftIds(List<Long> giftIds) {
        this.giftIds = giftIds;
    }

    public LocalDateTime getEstimatedArrival() {
        return estimatedArrival;
    }

    public void setEstimatedArrival(LocalDateTime estimatedArrival) {
        this.estimatedArrival = estimatedArrival;
    }
}