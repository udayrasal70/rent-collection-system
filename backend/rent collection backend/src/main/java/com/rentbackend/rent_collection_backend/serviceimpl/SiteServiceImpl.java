package com.rentbackend.rent_collection_backend.serviceimpl;

import com.rentbackend.rent_collection_backend.dto.SiteResponse;
import com.rentbackend.rent_collection_backend.entity.User;
import com.rentbackend.rent_collection_backend.entity.Site;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.rentbackend.rent_collection_backend.repository.SiteRepository;
import com.rentbackend.rent_collection_backend.repository.UserRepository;
import com.rentbackend.rent_collection_backend.service.SiteService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SiteServiceImpl implements SiteService {

    private final SiteRepository siteRepository;
    private final UserRepository userRepository;

    @Override
    public List<SiteResponse> getSitesByAdmin(String email) {

        User admin = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        List<Site> sites = siteRepository.findByAdmin(admin);

        return sites.stream().map(site ->
                SiteResponse.builder()
                        .id(site.getId())
                        .siteName(site.getSiteName())
                        .location(site.getLocation())
                        .build()
        ).toList();
    }

    @Override
    public String addSite(Site site) {
        Site result=siteRepository.save(site);
        return result.getId()+" ssite added sucessfully";
    }
}
