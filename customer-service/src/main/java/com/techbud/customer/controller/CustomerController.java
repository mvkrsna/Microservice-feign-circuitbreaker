package com.techbud.customer.controller;

import com.techbud.customer.models.CustomerRequest;
import com.techbud.customer.models.CustomerResponse;
import com.techbud.customer.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    @Autowired
    CustomerService service;

    @GetMapping
    public ResponseEntity<?> getCustomerById(@RequestParam String customerId) {
       CustomerResponse response = service.getCustomerById(customerId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> saveCustomerInformation(@RequestBody CustomerRequest request) {
        boolean result = service.saveCustomerInformation(request);
        return new ResponseEntity<>(result ? "Saved" : "Not Saved", HttpStatus.OK);
    }
}
