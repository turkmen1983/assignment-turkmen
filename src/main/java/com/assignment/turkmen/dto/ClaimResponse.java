package com.assignment.turkmen.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClaimResponse {
    private Long claimId;
    private String itemName;
    private String place;
    private int quantity;
    private Long userId;
}
