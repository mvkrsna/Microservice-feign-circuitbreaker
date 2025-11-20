package com.techbud.order.repository;

import com.mongodb.client.result.UpdateResult;
import com.techbud.order.entity.Orders;
import com.techbud.order.models.OrderRequest;
import com.techbud.order.models.OrderResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public class OrderRepository {

    @Autowired
    MongoTemplate mongoTemplate;

    public boolean saveOrder(OrderRequest request) {
        Query query = new Query(Criteria.where("name").is(request.getName()));
        Update update = new Update().set("customerId", request.getCustomerId())
                .set("orderId", UUID.randomUUID().toString())
                .set("name", request.getName())
                .set("price", request.getPrice())
                .set("quantity", request.getQuantity())
                ;

        UpdateResult result = mongoTemplate.upsert(query, update, Orders.class);
        System.out.println(result);
        return result.wasAcknowledged();
    }

    public Orders getOrderById(String orderId) {
        Query query = new Query(Criteria.where("orderId").is(orderId));
        return mongoTemplate.findOne(query, Orders.class);
    }

    public List<Orders> getOrdersByCustomerId(String customerId) {
        Query query = new Query(Criteria.where("customerId").is(customerId));
        return mongoTemplate.find(query, Orders.class);
    }
}
