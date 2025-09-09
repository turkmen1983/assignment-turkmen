package com.assignment.turkmen.controller;


import com.assignment.turkmen.dto.AdminClaimViewDto;
import com.assignment.turkmen.service.AdminService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@Tag(name = "Admin", description = "Administrative endpoints")
public class AdminController {

    private final AdminService adminService;

    @Operation(summary = "List all claims with user info")
    @GetMapping("/claims")
    public ResponseEntity<List<AdminClaimViewDto>> listClaims() {
        return ResponseEntity.ok(adminService.getAllClaims());
    }
}
