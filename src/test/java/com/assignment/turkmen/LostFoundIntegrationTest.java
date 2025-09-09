package com.assignment.turkmen;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;

import java.io.ByteArrayOutputStream;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * End-to-end tests using the real Spring context, H2 and MockMvc.
 */
@SpringBootTest
@AutoConfigureMockMvc
class LostFoundIntegrationTest {

    @Autowired MockMvc mockMvc;
    @Autowired ObjectMapper om;

    @Test
    void fullFlow_createClaimAdmin_and_uploadPdf() throws Exception {
        // 1) Create a single item
        String createItemJson = """
            { "itemName":"Laptop", "place":"Airport", "quantity":2 }
        """;

        mockMvc.perform(post("/api/items")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(createItemJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", notNullValue()))
                .andExpect(jsonPath("$.itemName").value("Laptop"))
                .andExpect(jsonPath("$.availableQuantity").value(2));

        // 2) Claim one unit
        String claimJson = """
            { "itemId":1, "userId":1, "quantity":1 }
        """;
        mockMvc.perform(post("/api/claims")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(claimJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.claimId", notNullValue()))
                .andExpect(jsonPath("$.itemName").value("Laptop"))
                .andExpect(jsonPath("$.quantity").value(1));

        // 3) Admin view should enrich with mock user name
        mockMvc.perform(get("/api/admin/claims"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(1))))
                .andExpect(jsonPath("$[0].userName", not(emptyOrNullString())));

        // 4) Upload a PDF containing 2 items in block format
        byte[] pdfBytes = buildPdf("""
            ItemName: Headphones
            Quantity: 2
            Place: Railway Station

            ItemName: Charger
            Quantity: 3
            Place: Library
            """);

        MockMultipartFile file = new MockMultipartFile(
                "file", "lostitems.pdf", "application/pdf", pdfBytes);

        mockMvc.perform(multipart("/api/items/upload").file(file))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].itemName", anyOf(is("Headphones"), is("Charger"))))
                .andExpect(jsonPath("$[1].itemName", anyOf(is("Headphones"), is("Charger"))));

        // 5) Items list should contain at least 3 (1 created + 2 uploaded)
        mockMvc.perform(get("/api/items"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(3))));
    }

    // Build a simple text-based PDF using PDFBox
    private static byte[] buildPdf(String text) throws Exception {
        try (PDDocument doc = new PDDocument(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            PDPage page = new PDPage(PDRectangle.A4);
            doc.addPage(page);
            try (PDPageContentStream cs = new PDPageContentStream(doc, page)) {
                cs.setFont(PDType1Font.HELVETICA, 12);
                cs.beginText();
                cs.newLineAtOffset(50, PDRectangle.A4.getHeight() - 50);
                for (String line : text.split("\\r?\\n")) {
                    cs.showText(line.replace("\t", " "));
                    cs.newLineAtOffset(0, -16);
                }
                cs.endText();
            }
            doc.save(out);
            return out.toByteArray();
        }
    }
}

