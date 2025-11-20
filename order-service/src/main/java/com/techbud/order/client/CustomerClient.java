package com.techbud.order.client;

import com.techbud.order.models.CustomerResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name="customer-service", url="http://localhost:8082")
public interface CustomerClient {

    @GetMapping("/api/customer")
    CustomerResponse getCustomerId(@RequestParam("customerId") String customerId);

}
