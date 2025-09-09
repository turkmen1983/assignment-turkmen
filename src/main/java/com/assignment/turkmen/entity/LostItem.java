package com.assignment.turkmen.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "lost_items",
        indexes = {
                @Index(name = "idx_lostitem_name", columnList = "item_name"),
                @Index(name = "idx_lostitem_place", columnList = "place")
        })
public class LostItem extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "item_name", nullable = false)
    private String itemName;

    @NotBlank
    @Column(name = "place", nullable = false)
    private String place;

    /**
     * Total quantity recorded from the upload (for traceability).
     */
    @Min(0)
    @Column(name = "total_quantity", nullable = false)
    private int totalQuantity;

    /**
     * Quantity that is still available to claim.
     */
    @Min(0)
    @Column(name = "available_quantity", nullable = false)
    private int availableQuantity;
}

