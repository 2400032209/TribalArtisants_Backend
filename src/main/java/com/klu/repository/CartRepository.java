package com.klu.repository;

import com.klu.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartRepository extends JpaRepository<CartItem, Long> {

    // ✅ FIXED
    List<CartItem> findByCustomer_Id(Long customerId);

    // ✅ FIXED
    Optional<CartItem> findByCustomer_IdAndProduct_Id(Long customerId, Long productId);
}