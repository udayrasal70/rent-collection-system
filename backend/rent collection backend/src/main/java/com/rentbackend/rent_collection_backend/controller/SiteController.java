package com.rentbackend.rent_collection_backend.controller;

import com.rentbackend.rent_collection_backend.dto.SiteResponse;
import com.rentbackend.rent_collection_backend.entity.Site;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.rentbackend.rent_collection_backend.service.SiteService;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/sites")
@RequiredArgsConstructor
public class SiteController {

    private final SiteService siteService;

    @GetMapping
    public ResponseEntity<List<SiteResponse>> getSites(Principal principal) {
        return ResponseEntity.ok(siteService.getSitesByAdmin(principal.getName()));
    }
    @PostMapping
    public String addSite(@RequestBody Site site){

        String status=siteService.addSite(site);
        return status;

    }
}
