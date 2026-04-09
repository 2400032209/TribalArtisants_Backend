package com.klu.repository;

import com.klu.entity.WishlistItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface WishlistRepository extends JpaRepository<WishlistItem, Long> {

    List<WishlistItem> findByCustomer_Id(Long customerId);

    Optional<WishlistItem> findByCustomer_IdAndProduct_Id(Long customerId, Long productId);
}