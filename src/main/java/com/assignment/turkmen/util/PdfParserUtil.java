package com.assignment.turkmen.util;

import com.assignment.turkmen.dto.CreateLostItemRequest;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class PdfParserUtil {

    /**
     * Parses a PDF file into a list of CreateLostItemRequest DTOs.
     * Assumes each line is: itemName,place,quantity
     */
    public static List<CreateLostItemRequest> parseLostItems(File file) throws IOException {
        List<CreateLostItemRequest> items = new ArrayList<>();

        try (PDDocument document = PDDocument.load(file)) {
            PDFTextStripper stripper = new PDFTextStripper();
            String text = stripper.getText(document);

            String[] lines = text.split("\\r?\\n");
            for (String line : lines) {
                if (line.trim().isEmpty() || line.toLowerCase().contains("item")) {
                    // skip header or empty line
                    continue;
                }

                String[] parts = line.split(",");
                if (parts.length >= 3) {
                    String itemName = parts[0].trim();
                    String place = parts[1].trim();
                    int quantity = Integer.parseInt(parts[2].trim());

                    items.add(CreateLostItemRequest.builder()
                            .itemName(itemName)
                            .place(place)
                            .quantity(quantity)
                            .build());
                }
            }
        }
        return items;
    }
}
