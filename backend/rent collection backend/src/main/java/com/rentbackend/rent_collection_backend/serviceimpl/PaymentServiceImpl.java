package com.rentbackend.rent_collection_backend.serviceimpl;

import com.rentbackend.rent_collection_backend.dto.PaymentResponse;
import com.rentbackend.rent_collection_backend.entity.Payment;
import com.rentbackend.rent_collection_backend.entity.Shop;
import com.rentbackend.rent_collection_backend.entity.User;
import com.rentbackend.rent_collection_backend.enums.PaymentMode;
import com.rentbackend.rent_collection_backend.enums.PaymentSource;
import com.rentbackend.rent_collection_backend.enums.PaymentStatus;
import com.rentbackend.rent_collection_backend.enums.Roles;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.rentbackend.rent_collection_backend.repository.PaymentRepository;
import com.rentbackend.rent_collection_backend.repository.ShopRepository;
import com.rentbackend.rent_collection_backend.repository.UserRepository;
import com.rentbackend.rent_collection_backend.service.PaymentService;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final ShopRepository shopRepository;
    private final PaymentRepository paymentRepository;
    private final UserRepository userRepository;

    @Override
    public PaymentResponse makePayment(Long shopId, Double amount, String userEmail) {

        Shop shop = shopRepository.findById(shopId)
                .orElseThrow(() -> new RuntimeException("Shop not found"));

        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        LocalDate today = LocalDate.now();

        if (paymentRepository.existsByShopAndPaymentDate(shop, today)) {
            throw new RuntimeException("Payment already done for today");
        }

        Payment payment = new Payment();
        payment.setShop(shop);
        payment.setAmountPaid(amount);
        payment.setPaymentDate(today);
        payment.setCreatedAt(LocalDateTime.now());
        payment.setStatus(PaymentStatus.SUCCESS);

        if (user.getRole() == Roles.OWNER) {
            payment.setSource(PaymentSource.OWNER);
            payment.setPaymentMode(PaymentMode.ONLINE);
        } else {
            payment.setSource(PaymentSource.COLLECTOR);
            payment.setPaymentMode(PaymentMode.CASH);
            payment.setCollector(user);
        }

        Payment saved = paymentRepository.save(payment);

        // 🔁 Convert to DTO
        return PaymentResponse.builder()
                .id(saved.getId())
                .amountPaid(saved.getAmountPaid())
                .paymentDate(saved.getPaymentDate())
                .paymentMode(saved.getPaymentMode().name())
                .status(saved.getStatus().name())
                .shopNumber(saved.getShop().getShopNumber())
                .siteName(saved.getShop().getSite().getSiteName())
                .build();
    }
}
