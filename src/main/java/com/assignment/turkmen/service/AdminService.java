package com.assignment.turkmen.service;

import com.assignment.turkmen.dto.AdminClaimViewDto;
import com.assignment.turkmen.entity.ItemClaim;
import com.assignment.turkmen.repository.ItemClaimRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final ItemClaimRepository itemClaimRepository;

    // Fake user service lookup
    private static final Map<Long, String> MOCK_USER_DB = Map.of(
            1L, "Alice",
            2L, "Bob",
            3L, "Charlie"
    );

    public List<AdminClaimViewDto> getAllClaims() {
        List<ItemClaim> claims = itemClaimRepository.findAll();

        return claims.stream()
                .map(claim -> AdminClaimViewDto.builder()
                        .claimId(claim.getId())
                        .itemName(claim.getLostItem().getItemName())
                        .place(claim.getLostItem().getPlace())
                        .claimedQuantity(claim.getQuantity())
                        .userId(claim.getUserId())
                        .userName(MOCK_USER_DB.getOrDefault(claim.getUserId(), "Unknown User"))
                        .build())
                .collect(Collectors.toList());
    }
}
