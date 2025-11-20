package com.techbud.customer.service;

import com.techbud.customer.entity.Customer;
import com.techbud.customer.exception.CustomerNotFoundException;
import com.techbud.customer.exception.CustomerPersistingException;
import com.techbud.customer.models.CustomerRequest;
import com.techbud.customer.models.CustomerResponse;
import com.techbud.customer.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    @Autowired
    CustomerRepository customerRepository;

    public CustomerResponse getCustomerById(String request) {
        Customer response = customerRepository.getCustomerById(request);
        if (response == null) {
            throw new CustomerNotFoundException("No CustomerFound for the request : "+request);
        } else {
            return new CustomerResponse(response.getCustomerId(), response.getCustomerName(), response.getEmail(), response.getLocation() );
        }
    }

    public boolean saveCustomerInformation(CustomerRequest request) {
        boolean result = customerRepository.saveCustomerInformation(request);
        if (!result) {
            throw new CustomerPersistingException("Exception Occurred while saving the member : " + request.customerName());
        } else{
            return true;
        }
    }
}
