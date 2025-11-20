package com.techbud.order.models;

import lombok.*;

@Builder
@Data
@Getter@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class OrderRequest {

    String customerId;
    String name;
    Double price;
    Integer quantity;
}
