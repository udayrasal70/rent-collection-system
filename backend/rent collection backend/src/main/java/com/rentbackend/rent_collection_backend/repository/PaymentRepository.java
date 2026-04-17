package com.rentbackend.rent_collection_backend.repository;

import com.rentbackend.rent_collection_backend.entity.Payment;
import com.rentbackend.rent_collection_backend.entity.Shop;
import com.rentbackend.rent_collection_backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    boolean existsByShopAndPaymentDate(Shop shop, LocalDate paymentDate);

    List<Payment> findByPaymentDate(LocalDate date);

    List<Payment> findByShop(Shop shop);

    List<Payment> findByCollector(User collector);

    @Query("SELECT SUM(p.amountPaid) FROM Payment p WHERE p.paymentDate = :date")
    Double getTodayCollection(@Param("date") LocalDate date);

    @Query("SELECT SUM(p.amountPaid) FROM Payment p WHERE MONTH(p.paymentDate) = :month AND YEAR(p.paymentDate) = :year")
    Double getMonthlyCollection(@Param("month") int month, @Param("year") int year);

    @Query("SELECT SUM(p.amountPaid) FROM Payment p WHERE p.shop.site.id = :siteId")
    Double getCollectionBySite(@Param("siteId") Long siteId);

    @Query("SELECT p.collector.id, SUM(p.amountPaid) FROM Payment p GROUP BY p.collector.id")
    List<Object[]> getCollectorPerformance();

    @Query("SELECT COUNT(p) FROM Payment p WHERE p.paymentDate = :date")
    Long countPaidShopsToday(@Param("date") LocalDate date);
}