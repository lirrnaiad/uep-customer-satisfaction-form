package edu.uep.customersatisfactionform.controller;

import edu.uep.customersatisfactionform.model.FeedbackEntry;
import edu.uep.customersatisfactionform.service.FeedbackEntryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/feedback-entries")
public class FeedbackEntryController {

    private final FeedbackEntryService feedbackEntryService;

    public FeedbackEntryController(FeedbackEntryService feedbackEntryService) {
        this.feedbackEntryService = feedbackEntryService;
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
}