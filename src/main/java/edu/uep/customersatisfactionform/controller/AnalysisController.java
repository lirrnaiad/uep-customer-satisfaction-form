package edu.uep.customersatisfactionform.controller;

import edu.uep.customersatisfactionform.model.FeedbackEntry;
import edu.uep.customersatisfactionform.service.AnalysisService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/analysis")
public class AnalysisController {

    private final AnalysisService analysisService;

    public AnalysisController(AnalysisService analysisService) {
        this.analysisService = analysisService;
    }

    @GetMapping("/all")
    public List<FeedbackEntry> getAllFeedback() {
        return analysisService.getAllFeedback();
    }

    @GetMapping("/filter")
    public List<FeedbackEntry> filterFeedback(
            @RequestParam(required = false) String divisionOffice,
            @RequestParam(required = false) String clientType,
            @RequestParam(required = false) LocalDate startDate,
            @RequestParam(required = false) LocalDate endDate) {
        return analysisService.filterFeedback(divisionOffice, clientType, startDate, endDate);
    }

    @GetMapping("/analytics")
    public Map<String, Object> getAnalytics() {
        return analysisService.getAnalytics();
    }

    @GetMapping("/average-score-per-category")
    public Map<String, Double> getAverageScorePerCategory(
            @RequestParam(required = false) String divisionOffice,
            @RequestParam(required = false) String clientType,
            @RequestParam(required = false) LocalDate startDate,
            @RequestParam(required = false) LocalDate endDate) {
        return analysisService.getAverageScorePerCategory(divisionOffice, clientType, startDate, endDate);
    }

    @GetMapping("/average-score-per-question")
    public Map<String, Double> getAverageScorePerQuestion(
            @RequestParam(required = false) String divisionOffice,
            @RequestParam(required = false) String clientType,
            @RequestParam(required = false) LocalDate startDate,
            @RequestParam(required = false) LocalDate endDate) {
        return analysisService.getAverageScorePerQuestion(divisionOffice, clientType, startDate, endDate);
    }


    @GetMapping("/export")
    public ResponseEntity<byte[]> exportData(@RequestParam String format) {
        List<FeedbackEntry> feedbackEntries = analysisService.getAllFeedback();
        return analysisService.exportData(format, feedbackEntries, "feedback_analysis");
    }
}