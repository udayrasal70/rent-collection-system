package com.rentbackend.rent_collection_backend.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ShopResponse {

    private Long id;
    private String shopNumber;
    private String shopName;
    private Double rentAmount;
    private String rentType;
    private String siteName;
    private String ownerName;
    private Boolean isPaidToday;
}
