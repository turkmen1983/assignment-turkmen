package com.assignment.turkmen.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "item_claims", indexes = {
        @Index(name = "idx_claim_user", columnList = "user_id"),
        @Index(name = "idx_claim_item", columnList = "lost_item_id")
})
public class ItemClaim extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * We keep userId as a simple Long and fetch the user name
     * from a mock User Service when needed.
     */
    @NotNull
    @Column(name = "user_id", nullable = false)
    private Long userId;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "lost_item_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_claim_lostitem"))
    private LostItem lostItem;

    @Min(1)
    @Column(name = "quantity", nullable = false)
    private int quantity;
}

