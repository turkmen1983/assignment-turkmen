package com.assignment.turkmen.util;

import com.assignment.turkmen.dto.CreateLostItemRequest;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class PdfParserUtil {

    public static List<CreateLostItemRequest> parseLostItems(File file) throws IOException {
        if (!isValidPdf(file)) {
            throw new IOException("Invalid or corrupted PDF file: " + file.getName());
        }

        try (PDDocument document = PDDocument.load(file)) {
            String text = new PDFTextStripper().getText(document);
            return parseText(text);
        } catch (IOException e) {
            throw new IOException("Failed to parse PDF file: " + file.getName(), e);
        }
    }

    private static boolean isValidPdf(File file) {
        try (PDDocument document = PDDocument.load(file)) {
            return document.getNumberOfPages() > 0;
        } catch (IOException e) {
            return false; // File is not a valid PDF
        }
    }

    static List<CreateLostItemRequest> parseText(String text) {
        List<CreateLostItemRequest> out = new ArrayList<>();
        String[] lines = text.split("\\r?\\n");

        // Detect CSV quickly
        for (String l : lines) {
            if (l.contains(",") && !l.toLowerCase().startsWith("itemname")) {
                // CSV mode
                for (String line : lines) {
                    String trimmed = line.trim();
                    if (trimmed.isEmpty() || trimmed.toLowerCase().startsWith("itemname")) continue;
                    String[] parts = trimmed.split(",");
                    if (parts.length >= 3) {
                        String itemName = parts[0].trim();
                        String place = parts[1].trim();
                        int quantity = safeInt(parts[2], 1);
                        out.add(new CreateLostItemRequest(itemName, place, quantity));
                    }
                }
                return out;
            }
        }

        // Block mode (ItemName:/Quantity:/Place:)
        String itemName = null, place = null;
        Integer quantity = null;

        for (String raw : lines) {
            String line = raw.trim();
            if (line.isEmpty()) continue; // ignore; we don't rely on blank lines anymore

            String lower = line.toLowerCase();

            if (lower.startsWith("itemname")) {
                // if we already collected a record, flush it before starting a new one
                if (itemName != null && place != null && quantity != null) {
                    out.add(new CreateLostItemRequest(itemName, place, quantity));
                    itemName = null; place = null; quantity = null;
                }
                itemName = afterColon(line);
            } else if (lower.startsWith("quantity")) {
                quantity = safeInt(afterColon(line), 1);
            } else if (lower.startsWith("place")) {
                place = afterColon(line);
            }
        }

        // flush last record
        if (itemName != null && place != null && quantity != null) {
            out.add(new CreateLostItemRequest(itemName, place, quantity));
        }
        return out;
    }
    private static String afterColon(String line) {
        int idx = line.indexOf(':');
        return (idx >= 0) ? line.substring(idx + 1).trim() : line.trim();
    }

    private static int safeInt(String s, int fallback) {
        try {
            return Integer.parseInt(s.trim());
        } catch (Exception e) {
            return fallback;
        }
    }
}