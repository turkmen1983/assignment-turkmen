package com.assignment.turkmen.service;

import com.assignment.turkmen.dto.AdminClaimViewDto;
import com.assignment.turkmen.entity.ItemClaim;
import com.assignment.turkmen.repository.ItemClaimRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final ItemClaimRepository itemClaimRepository;
    private final UserService userService; // <-- injected mock user service

    @Transactional(readOnly = true)
    public List<AdminClaimViewDto> getAllClaims() {
        return itemClaimRepository.findAllFetchItem()    // <-- use fetch-join method
                .stream()
                .map(claim -> AdminClaimViewDto.builder()
                        .claimId(claim.getId())
                        .itemName(claim.getLostItem().getItemName())
                        .place(claim.getLostItem().getPlace())
                        .claimedQuantity(claim.getQuantity())
                        .userId(claim.getUserId())
                        .userName(userService.getUserNameById(claim.getUserId()))
                        .build())
                .toList();
    }
}

