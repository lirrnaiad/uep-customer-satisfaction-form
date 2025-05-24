package edu.uep.customersatisfactionform.service;

import edu.uep.customersatisfactionform.model.FeedbackEntry;
import java.util.List;

public interface FeedbackEntryService {
    List<FeedbackEntry> getAllFeedbackEntries();
    FeedbackEntry getFeedbackEntryById(Long id);
    FeedbackEntry saveFeedbackEntry(FeedbackEntry feedbackEntry);
    void deleteFeedbackEntry(Long id);
}