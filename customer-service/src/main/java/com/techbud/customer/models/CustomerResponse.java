package com.techbud.customer.models;

import lombok.Builder;

@Builder
public record CustomerResponse(String customerId, // Changed to String for MongoDB ObjectId
                               String customerName,
                               String email,
                               String location) {
}
