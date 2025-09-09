package com.assignment.turkmen.repository;

import com.assignment.turkmen.entity.ItemClaim;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ItemClaimRepository extends JpaRepository<ItemClaim, Long> {

    List<ItemClaim> findByUserId(Long userId);

    // NEW: eagerly fetch the lostItem association for DTO mapping
    @Query("select c from ItemClaim c join fetch c.lostItem where c.userId = :userId")
    List<ItemClaim> findByUserIdFetchItem(@Param("userId") Long userId);

    // NEW: for admin list enriched with items
    @Query("select c from ItemClaim c join fetch c.lostItem")
    List<ItemClaim> findAllFetchItem();
}
