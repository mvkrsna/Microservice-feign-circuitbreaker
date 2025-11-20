package com.techbud.order.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection="orders")
public class Orders {

    @Id
    private String _id;
    private String customerId;
    private String orderId;
    private String name;
    private Double price;
    private Integer quantity;

}
