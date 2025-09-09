package com.assignment.turkmen;

import com.assignment.turkmen.dto.ClaimRequest;
import com.assignment.turkmen.dto.ClaimResponse;
import com.assignment.turkmen.dto.CreateLostItemRequest;
import com.assignment.turkmen.service.ClaimService;
import com.assignment.turkmen.service.LostItemService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ClaimServiceTest {

    @Autowired LostItemService lostItemService;
    @Autowired ClaimService claimService;

    @BeforeEach
    void seed() {
        lostItemService.createLostItem(new CreateLostItemRequest("Umbrella", "Lobby", 1));
    }

    @Test
    void claimHappyPath() {
        ClaimResponse r = claimService.claimItem(
                ClaimRequest.builder().itemId(1L).userId(2L).quantity(1).build());
        assertNotNull(r.getClaimId());
        assertEquals(1, r.getQuantity());
        assertEquals("Umbrella", r.getItemName());
    }

    @Test
    void claimTooMuch_throws() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
                claimService.claimItem(ClaimRequest.builder()
                        .itemId(1L).userId(3L).quantity(5).build()));
        assertTrue(ex.getMessage().toLowerCase().contains("not enough"));
    }
}
