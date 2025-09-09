package com.assignment.turkmen.controller;

import com.assignment.turkmen.dto.CreateLostItemRequest;
import com.assignment.turkmen.dto.LostItemDto;
import com.assignment.turkmen.service.LostItemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/items")
@RequiredArgsConstructor
@Tag(name = "Lost Items", description = "Create, list, and bulk-upload lost items")
public class LostItemController {

    private final LostItemService lostItemService;

    @Operation(summary = "List all lost items")
    @GetMapping
    public ResponseEntity<List<LostItemDto>> getAll() {
        return ResponseEntity.ok(lostItemService.getAllItems());
    }

    @Operation(summary = "Create a single lost item")
    @PostMapping
    public ResponseEntity<LostItemDto> create(@Valid @RequestBody CreateLostItemRequest request) {
        return ResponseEntity.ok(lostItemService.createLostItem(request));
    }

    @Operation(summary = "Bulk upload lost items from PDF",
            description = "Upload a PDF where each non-header line is: itemName,place,quantity")
    @PostMapping(path = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<List<LostItemDto>> upload(@RequestPart("file") MultipartFile file) throws IOException {
        return ResponseEntity.ok(lostItemService.uploadLostItemsFromPdf(file));
    }
}

