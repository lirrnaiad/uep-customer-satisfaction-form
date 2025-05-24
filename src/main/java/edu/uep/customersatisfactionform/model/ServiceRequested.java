package edu.uep.customersatisfactionform.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
public class ServiceRequested {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long serviceId;

    private String text;

    @OneToOne(optional = false)
    @JoinColumn(name = "feedback_entry_id", nullable = false)
    @JsonIgnore
    private FeedbackEntry feedbackEntry;

    // Getters and setters
    public Long getServiceId() {
        return serviceId;
    }

    public void setServiceId(Long serviceId) {
        this.serviceId = serviceId;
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