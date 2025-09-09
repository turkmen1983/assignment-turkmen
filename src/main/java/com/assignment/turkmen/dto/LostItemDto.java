package com.assignment.turkmen.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LostItemDto {
    private Long id;

    @NotBlank
    private String itemName;

    @NotBlank
    private String place;

    @Min(0)
    private int availableQuantity;
}
