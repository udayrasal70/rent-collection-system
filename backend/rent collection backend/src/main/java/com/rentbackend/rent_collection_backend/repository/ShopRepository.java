package com.rentbackend.rent_collection_backend.repository;

import com.rentbackend.rent_collection_backend.entity.Shop;
import com.rentbackend.rent_collection_backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ShopRepository extends JpaRepository<Shop, Long> {

    List<Shop> findBySiteId(Long siteId);

    List<Shop> findByShopOwner(User owner);

}
