package com.assignment.turkmen.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdminClaimViewDto {
    private Long claimId;
    private String itemName;
    private String place;
    private int claimedQuantity;
    private Long userId;
    private String userName; // fetched from mock User Service
}
