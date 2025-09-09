package com.assignment.turkmen.repository;

import com.assignment.turkmen.entity.LostItem;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LostItemRepository extends JpaRepository<LostItem, Long> {
    List<LostItem> findByItemNameIgnoreCase(String itemName);
    List<LostItem> findByPlaceIgnoreCase(String place);
}
