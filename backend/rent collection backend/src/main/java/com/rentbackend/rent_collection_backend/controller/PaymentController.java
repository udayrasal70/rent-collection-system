package com.rentbackend.rent_collection_backend.controller;

import com.rentbackend.rent_collection_backend.dto.PaymentResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.rentbackend.rent_collection_backend.service.PaymentService;

import java.security.Principal;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/{shopId}")
    public ResponseEntity<PaymentResponse> makePayment(
            @PathVariable Long shopId,
            @RequestParam Double amount,
            Principal principal
    ) {
        return ResponseEntity.ok(
                paymentService.makePayment(shopId, amount, principal.getName())
        );
    }
}