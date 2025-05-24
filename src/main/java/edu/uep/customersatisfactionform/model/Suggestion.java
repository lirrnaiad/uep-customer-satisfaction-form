package edu.uep.customersatisfactionform.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
public class Suggestion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long suggestionId;

    private String text;

    @OneToOne
    @JoinColumn(name = "feedback_entry_id", nullable = false)
    @JsonIgnore
    private FeedbackEntry feedbackEntry;

    // Getters and setters
    public Long getSuggestionId() {
        return suggestionId;
    }

    public void setSuggestionId(Long suggestionId) {
        this.suggestionId = suggestionId;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public FeedbackEntry getFeedbackEntry() {
        return feedbackEntry;
    }

    public void setFeedbackEntry(FeedbackEntry feedbackEntry) {
        this.feedbackEntry = feedbackEntry;
    }
}