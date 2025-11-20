package com.techbud.order.service;

import com.techbud.order.client.CustomerClient;
import com.techbud.order.exception.CustomerNotFoundException;
import com.techbud.order.models.CustomerResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClientService {

    @Autowired
    private CustomerClient client;

    @CircuitBreaker(name="customerServiceCB", fallbackMethod="fallbackGetCustomer")
    public CustomerResponse getCustomer(String customerId) {
        CustomerResponse response = client.getCustomerId(customerId);
        if (null != response) {
            System.out.println(response);
        } else {
            throw new CustomerNotFoundException("Customer not found to place the Order");
        }
        return response;
    }

    public CustomerResponse fallbackGetCustomer(String customerId, Throwable t) {
        System.out.println("Inside circuit breaker fallbackGetCustomer, cause - " + t.toString());
        return new CustomerResponse("default", "default", "default", "default", t.getMessage(), true);
    }
}
