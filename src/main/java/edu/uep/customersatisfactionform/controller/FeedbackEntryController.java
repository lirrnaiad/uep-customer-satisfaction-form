package edu.uep.customersatisfactionform.controller;

import edu.uep.customersatisfactionform.model.FeedbackEntry;
import edu.uep.customersatisfactionform.service.FeedbackEntryService;
import edu.uep.customersatisfactionform.service.AnalysisService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/feedback-entries")
public class FeedbackEntryController {

    private final FeedbackEntryService feedbackEntryService;
    private final AnalysisService analysisService;

    public FeedbackEntryController(FeedbackEntryService feedbackEntryService, AnalysisService analysisService) {
        this.feedbackEntryService = feedbackEntryService;
        this.analysisService = analysisService;
    }

    @GetMapping
    public List<FeedbackEntry> getAllFeedbackEntries() {
        return feedbackEntryService.getAllFeedbackEntries();
    }

    @GetMapping("/{id}")
    public ResponseEntity<FeedbackEntry> getFeedbackEntryById(@PathVariable Long id) {
        FeedbackEntry feedbackEntry = feedbackEntryService.getFeedbackEntryById(id);
        return feedbackEntry != null ? ResponseEntity.ok(feedbackEntry) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public FeedbackEntry createFeedbackEntry(@RequestBody FeedbackEntry feedbackEntry) {
        return feedbackEntryService.saveFeedbackEntry(feedbackEntry);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FeedbackEntry> updateFeedbackEntry(@PathVariable Long id, @RequestBody FeedbackEntry feedbackEntry) {
        FeedbackEntry existingFeedbackEntry = feedbackEntryService.getFeedbackEntryById(id);
        if (existingFeedbackEntry == null) {
            return ResponseEntity.notFound().build();
        }
        feedbackEntry.setEntryId(id);
        return ResponseEntity.ok(feedbackEntryService.saveFeedbackEntry(feedbackEntry));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFeedbackEntry(@PathVariable Long id) {
        feedbackEntryService.deleteFeedbackEntry(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/export/csv")
    public ResponseEntity<byte[]> exportFeedbackToCSV() {
        List<FeedbackEntry> feedbackEntries = feedbackEntryService.getAllFeedbackEntries();
        return analysisService.exportData("csv", feedbackEntries, "feedback");
    }

    @GetMapping("/export/pdf")
    public ResponseEntity<byte[]> exportFeedbackToPDF() {
        List<FeedbackEntry> feedbackEntries = feedbackEntryService.getAllFeedbackEntries();
        return analysisService.exportData("pdf", feedbackEntries, "feedback");
    }
}