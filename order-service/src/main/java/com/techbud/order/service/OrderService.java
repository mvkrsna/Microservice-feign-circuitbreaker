package com.techbud.order.service;

import com.techbud.order.entity.Orders;
import com.techbud.order.exception.CustomerNotFoundException;
import com.techbud.order.exception.OrderNotFoundException;
import com.techbud.order.exception.OrderPersistingException;
import com.techbud.order.models.CustomerResponse;
import com.techbud.order.models.OrderRequest;
import com.techbud.order.models.OrderResponse;
import com.techbud.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    @Autowired
    ClientService clientService;

    @Autowired
    OrderRepository orderRepository;

    public OrderResponse getOrderById(String request) {
        Orders response = orderRepository.getOrderById(request);
        if (response == null) {
            throw new OrderNotFoundException("No CustomerFound for the request : "+request);
        } else {
            return new OrderResponse(response.getCustomerId(), response.getName(),response.getPrice(), response.getQuantity());
        }
    }

    public boolean saveOrderInformation(OrderRequest request) {

        CustomerResponse customerInfo = clientService.getCustomer(request.getCustomerId());
        if (customerInfo.isError()) {
            throw new CustomerNotFoundException("Customer not found for " + request.getCustomerId() );
        }
        request.setName(customerInfo.customerName());

        // setting the customer's information in the order request record
        boolean result = orderRepository.saveOrder(request);
        if (!result) {
            throw new OrderPersistingException("Exception Occurred while saving the member : " + request);
        } else{
            return true;
        }
    }

    public List<OrderResponse> getOrdersByCustomerId(String customerId) {
        List<Orders> responses = orderRepository.getOrdersByCustomerId(customerId);
        if (null != responses) {
            return responses.stream()
                    .map(response -> OrderResponse.builder().customerId(response.getCustomerId())
                            .name(response.getName())
                            .price(response.getPrice())
                            .quantity(response.getQuantity())
                            .build()
                    ).toList();
        }
        return Collections.emptyList();
    }
}
