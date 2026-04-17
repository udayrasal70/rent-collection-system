package com.rentbackend.rent_collection_backend.entity;

import com.rentbackend.rent_collection_backend.enums.PaymentMode;
import com.rentbackend.rent_collection_backend.enums.PaymentSource;
import com.rentbackend.rent_collection_backend.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(
        uniqueConstraints = @UniqueConstraint(columnNames = {"shop_id", "paymentDate"})
)
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double amountPaid;

    private LocalDate paymentDate;

    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    private PaymentMode paymentMode;   // CASH / ONLINE

    @Enumerated(EnumType.STRING)
    private PaymentStatus status;     // SUCCESS / PENDING

    @Enumerated(EnumType.STRING)
    private PaymentSource source;     // OWNER / COLLECTOR

    @ManyToOne
    @JoinColumn(name = "shop_id")
    private Shop shop;

    @ManyToOne
    @JoinColumn(name = "collector_id")
    private User collector;   // nullable if owner pays
}