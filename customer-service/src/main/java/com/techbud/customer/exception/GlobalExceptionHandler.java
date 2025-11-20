package com.techbud.customer.exception;

import com.techbud.customer.models.CustomerRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<ProblemDetail> handleCustomerNotFoundException(CustomerNotFoundException ex) {
        ProblemDetail problemDetail = ProblemDetail.forStatus(HttpStatus.NOT_FOUND);
        problemDetail.setDetail("Customer Not Found: " + ex.getMessage());
        problemDetail.setTitle("Customer Not Found!");
        problemDetail.setStatus(HttpStatus.NOT_FOUND);
        problemDetail.setProperty("TimeStamp", Instant.now());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(problemDetail);
    }

    @ExceptionHandler(CustomerPersistingException.class)
    public ResponseEntity<?> handleCustomerPersistingException(CustomerPersistingException ex) {
        return new ResponseEntity<>("Customer Not Saved: " + ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
