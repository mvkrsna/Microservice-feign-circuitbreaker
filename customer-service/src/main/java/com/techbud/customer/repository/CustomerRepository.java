package com.techbud.customer.repository;

import com.mongodb.client.result.UpdateResult;
import com.techbud.customer.entity.Customer;
import com.techbud.customer.models.CustomerRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class CustomerRepository {

    private final MongoTemplate mongoTemplate;

    public void saveCustomer(Customer customer) {
        mongoTemplate.save(customer);
    }

    public Customer getCustomerById(String request) {
        Query query = new Query(Criteria.where("customerId").is(request));
        return mongoTemplate.findOne(query, Customer.class);
    }

    public Boolean saveCustomerInformation(CustomerRequest request) {
        Query query = new Query(Criteria.where("customerName").is(request.customerName()));
        Update update = new Update().set("location", request.location())
                .set("customerId", request.customerId())
                .set("email", request.email());

        UpdateResult result = mongoTemplate.upsert(query, update, Customer.class);
        System.out.println(result);
        return true;
    }

}
