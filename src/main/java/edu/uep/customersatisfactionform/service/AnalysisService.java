package edu.uep.customersatisfactionform.service;

import edu.uep.customersatisfactionform.model.FeedbackEntry;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface AnalysisService {
    List<FeedbackEntry> getAllFeedback();
    List<FeedbackEntry> filterFeedback(String divisionOffice, String clientType, LocalDate startDate, LocalDate endDate);
    Map<String, Object> getAnalytics();
    Map<String, Double> getAverageScorePerCategory(String divisionOffice, String clientType, LocalDate startDate, LocalDate endDate);
    Map<String, Double> getAverageScorePerQuestion(String divisionOffice, String clientType, LocalDate startDate, LocalDate endDate);
    public ResponseEntity<byte[]> exportData(String format, List<?> data, String filename);
}