package com.assignment.turkmen.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClaimRequest {

    @NotNull
    private Long itemId;

    @NotNull
    private Long userId;

    @Min(1)
    private int quantity;
}

