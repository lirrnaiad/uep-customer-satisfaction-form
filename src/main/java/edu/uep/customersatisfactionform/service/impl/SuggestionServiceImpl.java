package edu.uep.customersatisfactionform.service.impl;

import edu.uep.customersatisfactionform.model.Suggestion;
import edu.uep.customersatisfactionform.repository.SuggestionRepository;
import edu.uep.customersatisfactionform.service.SuggestionService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SuggestionServiceImpl implements SuggestionService {

    private final SuggestionRepository suggestionRepository;

    public SuggestionServiceImpl(SuggestionRepository suggestionRepository) {
        this.suggestionRepository = suggestionRepository;
    }

    @Override
    public List<Suggestion> getAllSuggestions() {
        return suggestionRepository.findAll();
    }

    @Override
    public Suggestion getSuggestionById(Long id) {
        Optional<Suggestion> suggestion = suggestionRepository.findById(id);
        return suggestion.orElse(null);
    }

    @Override
    public Suggestion saveSuggestion(Suggestion suggestion) {
        return suggestionRepository.save(suggestion);
    }

    @Override
    public void deleteSuggestion(Long id) {
        suggestionRepository.deleteById(id);
    }
}