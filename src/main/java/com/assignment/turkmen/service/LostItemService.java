package com.assignment.turkmen.service;

import com.assignment.turkmen.dto.CreateLostItemRequest;
import com.assignment.turkmen.dto.LostItemDto;
import com.assignment.turkmen.entity.LostItem;
import com.assignment.turkmen.repository.LostItemRepository;
import com.assignment.turkmen.util.PdfParserUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LostItemService {

    private final LostItemRepository lostItemRepository;

    public LostItemDto createLostItem(CreateLostItemRequest request) {
        LostItem item = new LostItem();
        item.setItemName(request.getItemName());
        item.setPlace(request.getPlace());
        item.setTotalQuantity(request.getQuantity());
        item.setAvailableQuantity(request.getQuantity());

        return mapToDto(lostItemRepository.save(item));
    }

    public List<LostItemDto> getAllItems() {
        return lostItemRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public List<LostItemDto> uploadLostItemsFromPdf(MultipartFile file) throws IOException {
        File tempFile = File.createTempFile("upload", ".pdf");
        file.transferTo(tempFile);

        List<CreateLostItemRequest> requests = PdfParserUtil.parseLostItems(tempFile);

        List<LostItemDto> saved = requests.stream()
                .map(this::createLostItem)
                .collect(Collectors.toList());

        if (!tempFile.delete()) {
            throw new IOException("Failed to delete temporary file: " + tempFile.getAbsolutePath());
        }

        return saved;
    }

    private LostItemDto mapToDto(LostItem entity) {
        return LostItemDto.builder()
                .id(entity.getId())
                .itemName(entity.getItemName())
                .place(entity.getPlace())
                .availableQuantity(entity.getAvailableQuantity())
                .build();
    }
}

