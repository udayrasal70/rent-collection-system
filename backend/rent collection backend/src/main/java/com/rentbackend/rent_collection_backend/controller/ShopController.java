package com.rentbackend.rent_collection_backend.controller;

import com.rentbackend.rent_collection_backend.dto.ShopResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.rentbackend.rent_collection_backend.service.ShopService;

import java.util.List;

@RestController
@RequestMapping("/api/shops")
@RequiredArgsConstructor
public class ShopController {

    private final ShopService shopService;

    @GetMapping("/site/{siteId}")
    public ResponseEntity<List<ShopResponse>> getShopsBySite(@PathVariable Long siteId) {
        return ResponseEntity.ok(shopService.getShopsBySite(siteId));
    }
}
