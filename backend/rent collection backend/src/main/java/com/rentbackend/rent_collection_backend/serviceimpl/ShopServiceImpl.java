package com.rentbackend.rent_collection_backend.serviceimpl;

import com.rentbackend.rent_collection_backend.dto.ShopResponse;
import com.rentbackend.rent_collection_backend.entity.Shop;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.rentbackend.rent_collection_backend.repository.PaymentRepository;
import com.rentbackend.rent_collection_backend.repository.ShopRepository;
import com.rentbackend.rent_collection_backend.service.ShopService;


import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ShopServiceImpl implements ShopService {

    private final ShopRepository shopRepository;
    private final PaymentRepository paymentRepository;

    @Override
    public List<ShopResponse> getShopsBySite(Long siteId) {

        List<Shop> shops = shopRepository.findBySiteId(siteId);

        return shops.stream().map(shop -> {

            boolean isPaid = paymentRepository
                    .existsByShopAndPaymentDate(shop, LocalDate.now());

            return ShopResponse.builder()
                    .id(shop.getId())
                    .shopNumber(shop.getShopNumber())
                    .shopName(shop.getShopName())
                    .rentAmount(shop.getRentAmount())
                    .rentType(shop.getRentType().name())
                    .siteName(shop.getSite().getSiteName())
                    .ownerName(shop.getCurrentOwnerName())
                    .isPaidToday(isPaid)
                    .build();

        }).toList();
    }
}