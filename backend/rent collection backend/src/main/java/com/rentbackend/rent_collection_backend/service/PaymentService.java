package com.rentbackend.rent_collection_backend.service;

import com.rentbackend.rent_collection_backend.dto.PaymentResponse;

public interface PaymentService {
    PaymentResponse makePayment(Long shopId, Double amount, String userEmail);

}
