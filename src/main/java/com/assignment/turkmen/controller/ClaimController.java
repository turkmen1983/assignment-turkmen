package com.assignment.turkmen.controller;

import com.assignment.turkmen.dto.ClaimRequest;
import com.assignment.turkmen.dto.ClaimResponse;
import com.assignment.turkmen.service.ClaimService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/claims")
@RequiredArgsConstructor
@Tag(name = "Claims", description = "Claim items and view your claims")
public class ClaimController {

    private final ClaimService claimService;

    @Operation(summary = "Claim an item")
    @PostMapping
    public ResponseEntity<ClaimResponse> claim(@Valid @RequestBody ClaimRequest request) {
        return ResponseEntity.ok(claimService.claimItem(request));
    }

    @Operation(summary = "List claims for a user")
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ClaimResponse>> getByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(claimService.getClaimsForUser(userId));
    }
}
