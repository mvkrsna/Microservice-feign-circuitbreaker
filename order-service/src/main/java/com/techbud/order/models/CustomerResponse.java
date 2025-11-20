package com.techbud.order.models;

import lombok.Builder;

@Builder
public record CustomerResponse(
        String customerId, // Changed to String for MongoDB ObjectId
        String customerName,
        String email,
        String location,
        String errorMessage,
        boolean isError
) {
}
