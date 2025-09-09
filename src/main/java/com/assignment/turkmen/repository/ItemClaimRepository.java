package com.assignment.turkmen.repository;

import com.assignment.turkmen.entity.ItemClaim;
import com.assignment.turkmen.entity.LostItem;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemClaimRepository extends JpaRepository<ItemClaim, Long> {
    List<ItemClaim> findByUserId(Long userId);
    List<ItemClaim> findByLostItem(LostItem item);
}
