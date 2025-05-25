package edu.uep.customersatisfactionform.service.impl;

import com.itextpdf.layout.properties.TextAlignment;
import edu.uep.customersatisfactionform.model.FeedbackEntry;
import edu.uep.customersatisfactionform.model.Response;
import edu.uep.customersatisfactionform.repository.FeedbackEntryRepository;
import edu.uep.customersatisfactionform.service.AnalysisService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class AnalysisServiceImpl implements AnalysisService {

    private final FeedbackEntryRepository feedbackEntryRepository;

    public AnalysisServiceImpl(FeedbackEntryRepository feedbackEntryRepository) {
        this.feedbackEntryRepository = feedbackEntryRepository;
    }

    @Override
    public List<FeedbackEntry> getAllFeedback() {
        return feedbackEntryRepository.findAll();
    }

    @Override
    public List<FeedbackEntry> filterFeedback(String divisionOffice, String clientType, LocalDate startDate, LocalDate endDate) {
        return feedbackEntryRepository.findAll().stream()
                .filter(entry ->
                        (divisionOffice == null || divisionOffice.trim().isEmpty() ||
                                entry.getDivisionOffice().equalsIgnoreCase(divisionOffice.trim())) &&
                                (clientType == null || clientType.trim().isEmpty() ||
                                        entry.getClientType().equalsIgnoreCase(clientType.trim())) &&
                                (startDate == null || !entry.getDateSubmitted().isBefore(startDate)) &&
                                (endDate == null || !entry.getDateSubmitted().isAfter(endDate))
                )
                .collect(Collectors.toList());
    }

    @Override
    public Map<String, Object> getAnalytics() {
        List<FeedbackEntry> feedbackEntries = feedbackEntryRepository.findAll();
        double averageScore = feedbackEntries.stream()
                .flatMap(entry -> entry.getResponses().stream())
                .mapToInt(response -> response.getScore())
                .average()
                .orElse(0.0);

        Map<String, Object> analytics = new HashMap<>();
        analytics.put("totalEntries", feedbackEntries.size());
        analytics.put("averageScore", averageScore);
        return analytics;
    }

    @Override
    public Map<String, Double> getAverageScorePerCategory(String divisionOffice, String clientType, LocalDate startDate, LocalDate endDate) {
        Map<String, Double> categoryScores = new HashMap<>();
        List<FeedbackEntry> filteredFeedback = filterFeedback(divisionOffice, clientType, startDate, endDate);

        filteredFeedback.stream()
                .flatMap(entry -> entry.getResponses().stream())
                .collect(Collectors.groupingBy(
                        response -> response.getQuestion().getCategory().getName(),
                        Collectors.averagingInt(Response::getScore)
                ))
                .forEach(categoryScores::put);

        return categoryScores;
    }

    @Override
    public Map<String, Double> getAverageScorePerQuestion(String divisionOffice, String clientType, LocalDate startDate, LocalDate endDate) {
        Map<String, Double> questionScores = new HashMap<>();
        List<FeedbackEntry> filteredFeedback = filterFeedback(divisionOffice, clientType, startDate, endDate);

        filteredFeedback.stream()
                .flatMap(entry -> entry.getResponses().stream())
                .collect(Collectors.groupingBy(
                        response -> response.getQuestion().getText(),
                        Collectors.averagingInt(Response::getScore)
                ))
                .forEach(questionScores::put);

        return questionScores;
    }

    @Override
    public ResponseEntity<byte[]> exportData(String format, List<?> data, String filename) {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        // Generate the filename with the current date
        String formattedDate = LocalDate.now().format(DateTimeFormatter.ofPattern("MM-dd-yyyy"));
        String fullFilename = filename + "_" + formattedDate;

        if ("csv".equalsIgnoreCase(format)) {
            try (PrintWriter writer = new PrintWriter(outputStream)) {
                // Write CSV headers dynamically based on data type
                if (!data.isEmpty()) {
                    Object firstItem = data.get(0);
                    if (firstItem instanceof FeedbackEntry) {
                        writer.println("Date Submitted,Division Office,Client Type,Name of Client,Address,Mobile Number,Average Score");
                        for (FeedbackEntry entry : (List<FeedbackEntry>) data) {
                            double averageScore = entry.getResponses().stream()
                                    .mapToInt(Response::getScore)
                                    .average()
                                    .orElse(0.0);
                            String address = entry.getAddress() != null
                                    ? "\"" + entry.getAddress().replace("\"", "\"\"") + "\""
                                    : "";
                            writer.printf("%s,%s,%s,%s,%s,%s,%.2f%n",
                                    entry.getDateSubmitted(),
                                    entry.getDivisionOffice(),
                                    entry.getClientType(),
                                    entry.getClientName() != null
                                            ? "\"" + entry.getClientName().replace("\"", "\"\"") + "\""
                                            : "",
                                    address,
                                    entry.getTelMobile(),
                                    averageScore);
                        }
                    }
                }
            } catch (Exception e) {
                throw new RuntimeException("Error generating CSV", e);
            }
        } else if ("pdf".equalsIgnoreCase(format)) {
            try {
                com.itextpdf.kernel.pdf.PdfWriter writer = new com.itextpdf.kernel.pdf.PdfWriter(outputStream);
                com.itextpdf.kernel.pdf.PdfDocument pdfDoc = new com.itextpdf.kernel.pdf.PdfDocument(writer);
                com.itextpdf.layout.Document document = new com.itextpdf.layout.Document(pdfDoc);

                // Add title
                document.add(new com.itextpdf.layout.element.Paragraph("Feedback Data")
                        .setFontSize(18)
                        .setBold()
                        .setTextAlignment(TextAlignment.CENTER));

                // Add table
                if (!data.isEmpty()) {
                    Object firstItem = data.get(0);
                    if (firstItem instanceof FeedbackEntry) {
                        com.itextpdf.layout.element.Table table = new com.itextpdf.layout.element.Table(7);
                        table.addHeaderCell("Date Submitted");
                        table.addHeaderCell("Division Office");
                        table.addHeaderCell("Client Type");
                        table.addHeaderCell("Name of Client");
                        table.addHeaderCell("Address");
                        table.addHeaderCell("Mobile Number");
                        table.addHeaderCell("Average Score");

                        for (FeedbackEntry entry : (List<FeedbackEntry>) data) {
                            double averageScore = entry.getResponses().stream()
                                    .mapToInt(Response::getScore)
                                    .average()
                                    .orElse(0.0);
                            table.addCell(entry.getDateSubmitted().toString());
                            table.addCell(entry.getDivisionOffice());
                            table.addCell(entry.getClientType());
                            table.addCell(entry.getClientName() != null ? entry.getClientName() : "N/A");
                            table.addCell(entry.getAddress() != null ? entry.getAddress() : "N/A");
                            table.addCell(entry.getTelMobile());
                            table.addCell(String.format("%.2f", averageScore));
                        }
                        document.add(table);
                    }
                }

                document.close();
            } catch (Exception e) {
                throw new RuntimeException("Error generating PDF", e);
            }
        }

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + fullFilename + "." + format)
                .contentType("csv".equalsIgnoreCase(format) ? MediaType.TEXT_PLAIN : MediaType.APPLICATION_PDF)
                .body(outputStream.toByteArray());
    }
}