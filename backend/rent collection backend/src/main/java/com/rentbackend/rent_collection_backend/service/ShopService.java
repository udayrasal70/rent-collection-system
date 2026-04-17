package com.rentbackend.rent_collection_backend.service;

import com.rentbackend.rent_collection_backend.dto.ShopResponse;

import java.util.List;

public interface ShopService {
    List<ShopResponse> getShopsBySite(Long siteId);
}
