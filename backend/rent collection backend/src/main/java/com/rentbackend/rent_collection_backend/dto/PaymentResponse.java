package com.rentbackend.rent_collection_backend.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class PaymentResponse {

    private Long id;
    private Double amountPaid;
    private LocalDate paymentDate;
    private String paymentMode;
    private String status;
    private String shopNumber;
    private String siteName;
}
