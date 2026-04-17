package com.rentbackend.rent_collection_backend.entity;

import com.rentbackend.rent_collection_backend.enums.RentType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Shop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String shopNumber;

    private String shopName;

    private Double rentAmount;

    @Enumerated(EnumType.STRING)
    private RentType rentType;

    @ManyToOne
    @JoinColumn(name = "site_id")
    private Site site;

    @ManyToOne
    @JoinColumn(name = "owner_id")
    private User shopOwner;   // tenant

    private String currentOwnerName;

    private Boolean isActive = true;
}