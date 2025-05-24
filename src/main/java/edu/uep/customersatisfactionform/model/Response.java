package edu.uep.customersatisfactionform.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
public class Response {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long responseId;

    private int score;

    @ManyToOne
    @JoinColumn(name = "feedback_entry_id", nullable = false)
    @JsonBackReference
    private FeedbackEntry feedbackEntry;

    @ManyToOne
    @JoinColumn(name = "question_id", nullable = false)
    private Question question;

    // Getters and setters
    public Long getResponseId() {
        return responseId;
    }

    public void setResponseId(Long responseId) {
        this.responseId = responseId;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public FeedbackEntry getFeedbackEntry() {
        return feedbackEntry;
    }

    public void setFeedbackEntry(FeedbackEntry feedbackEntry) {
        this.feedbackEntry = feedbackEntry;
    }

    public Question getQuestion() {
        return question;
    }

    public void setQuestion(Question question) {
        this.question = question;
    }
}