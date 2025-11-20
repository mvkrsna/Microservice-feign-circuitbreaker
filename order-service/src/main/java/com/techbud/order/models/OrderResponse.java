package com.techbud.order.models;

import lombok.Builder;

@Builder
public record OrderResponse(
         String customerId,
         String name,
         Double price,
         Integer quantity
) {
}
