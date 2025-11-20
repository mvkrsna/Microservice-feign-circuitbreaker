package com.techbud.customer.models;

public record CustomerRequest(String customerId, // Changed to String for MongoDB ObjectId
                              String customerName,
                              String email,
                              String location) {
}
