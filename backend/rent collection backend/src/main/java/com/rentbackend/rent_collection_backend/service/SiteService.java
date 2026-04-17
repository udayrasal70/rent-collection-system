package com.rentbackend.rent_collection_backend.service;

import com.rentbackend.rent_collection_backend.dto.SiteResponse;
import com.rentbackend.rent_collection_backend.entity.Site;

import java.util.List;

public interface SiteService {
    List<SiteResponse> getSitesByAdmin(String email);
    String addSite(Site addsite);
}
