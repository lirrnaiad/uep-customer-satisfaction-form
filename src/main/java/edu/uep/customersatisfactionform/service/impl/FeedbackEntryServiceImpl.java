package edu.uep.customersatisfactionform.service.impl;

import edu.uep.customersatisfactionform.model.FeedbackEntry;
import edu.uep.customersatisfactionform.model.Question;
import edu.uep.customersatisfactionform.model.Response;
import edu.uep.customersatisfactionform.repository.FeedbackEntryRepository;
import edu.uep.customersatisfactionform.repository.QuestionRepository;
import edu.uep.customersatisfactionform.service.FeedbackEntryService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FeedbackEntryServiceImpl implements FeedbackEntryService {

    private final FeedbackEntryRepository feedbackEntryRepository;
    private final QuestionRepository questionRepository;

    public FeedbackEntryServiceImpl(FeedbackEntryRepository feedbackEntryRepository, QuestionRepository questionRepository) {
        this.feedbackEntryRepository = feedbackEntryRepository;
        this.questionRepository = questionRepository;
    }

    @Override
    public List<FeedbackEntry> getAllFeedbackEntries() {
        return feedbackEntryRepository.findAll();
    }

    @Override
    public FeedbackEntry getFeedbackEntryById(Long id) {
        Optional<FeedbackEntry> feedbackEntry = feedbackEntryRepository.findById(id);
        return feedbackEntry.orElse(null);
    }

    @Override
    public FeedbackEntry saveFeedbackEntry(FeedbackEntry feedbackEntry) {
        for (int i = 0; i < feedbackEntry.getResponses().size(); i++) {
            Response response = feedbackEntry.getResponses().get(i);
            response.setFeedbackEntry(feedbackEntry);
            response.setQuestion(fetchQuestionById((long) i + 1));
        }
        return feedbackEntryRepository.save(feedbackEntry);
    }

    @Override
    public void deleteFeedbackEntry(Long id) {
        feedbackEntryRepository.deleteById(id);
    }

    private Question fetchQuestionById(Long questionId) {
        return questionRepository.findById(questionId)
                .orElseThrow(() -> new RuntimeException("Question not found with id: " + questionId));
    }
}