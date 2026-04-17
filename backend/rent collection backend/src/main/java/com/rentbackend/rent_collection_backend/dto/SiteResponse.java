package com.rentbackend.rent_collection_backend.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SiteResponse {

    private Long id;
    private String siteName;
    private String location;
}
