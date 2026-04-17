package com.rentbackend.rent_collection_backend.repository;

import com.rentbackend.rent_collection_backend.entity.Site;
import com.rentbackend.rent_collection_backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SiteRepository extends JpaRepository<Site, Long> {

    List<Site> findByAdmin(User admin);
    Site save(Site addsite);

}
