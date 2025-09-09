package com.assignment.turkmen.service;

import com.assignment.turkmen.dto.ClaimRequest;
import com.assignment.turkmen.dto.ClaimResponse;
import com.assignment.turkmen.entity.ItemClaim;
import com.assignment.turkmen.entity.LostItem;
import com.assignment.turkmen.repository.ItemClaimRepository;
import com.assignment.turkmen.repository.LostItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClaimService {

    private final LostItemRepository lostItemRepository;
    private final ItemClaimRepository itemClaimRepository;

    @Transactional
    public ClaimResponse claimItem(ClaimRequest request) {
        LostItem item = lostItemRepository.findById(request.getItemId())
                .orElseThrow(() -> new IllegalArgumentException("Item not found"));

        if (item.getAvailableQuantity() < request.getQuantity()) {
            throw new IllegalArgumentException("Not enough quantity available");
        }

        item.setAvailableQuantity(item.getAvailableQuantity() - request.getQuantity());
        lostItemRepository.save(item);

        ItemClaim claim = new ItemClaim();
        claim.setUserId(request.getUserId());
        claim.setLostItem(item);
        claim.setQuantity(request.getQuantity());

        ItemClaim saved = itemClaimRepository.save(claim);

        return ClaimResponse.builder()
                .claimId(saved.getId())
                .itemName(item.getItemName())
                .place(item.getPlace())
                .quantity(saved.getQuantity())
                .userId(saved.getUserId())
                .build();
    }

    @Transactional(readOnly = true)
    public List<ClaimResponse> getClaimsForUser(Long userId) {
        return itemClaimRepository.findByUserIdFetchItem(userId)   // <-- use fetch-join method
                .stream()
                .map(claim -> ClaimResponse.builder()
                        .claimId(claim.getId())
                        .itemName(claim.getLostItem().getItemName())
                        .place(claim.getLostItem().getPlace())
                        .quantity(claim.getQuantity())
                        .userId(claim.getUserId())
                        .build())
                .toList();
    }
}

