package com.rentbackend.rent_collection_backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Site {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String siteName;

    private String location;

    @ManyToOne
    @JoinColumn(name = "admin_id")
    private User admin;   // software owner

    private Boolean isActive = true;
}