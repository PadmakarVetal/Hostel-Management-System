package com.example.demo.service;



import java.io.ByteArrayOutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;

import org.springframework.stereotype.Service;
import org.xhtmlrenderer.pdf.ITextRenderer;


@Service
public class ReceiptService {

    public byte[] generateReceipt(String receiptNumber,
                                  String studentName,
                                  String prn,
                                  Double paidAmount,
                                  Double dueAmount) {

        try {

            // 🔹 1. Load HTML template
            String html = new String(
                    Files.readAllBytes(
                            Paths.get("src/main/resources/templates/receipt.html")
                    )
            );

            // 🔹 2. Replace placeholders
            html = html.replace("${receiptNumber}", receiptNumber);
            html = html.replace("${studentName}", studentName);
            html = html.replace("${prn}", prn);
            html = html.replace("${paidAmount}", String.valueOf(paidAmount));
            html = html.replace("${dueAmount}", String.valueOf(dueAmount));
            html = html.replace("${paymentDate}", LocalDate.now().toString());

            // 🔹 3. Convert HTML to PDF
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

            ITextRenderer renderer = new ITextRenderer();
            renderer.setDocumentFromString(html);
            renderer.layout();
            renderer.createPDF(outputStream);

            return outputStream.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("Error generating receipt PDF", e);
        }
    }
}