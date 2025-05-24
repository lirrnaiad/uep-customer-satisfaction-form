package edu.uep.customersatisfactionform.service;

import edu.uep.customersatisfactionform.model.Suggestion;
import java.util.List;

public interface SuggestionService {
    List<Suggestion> getAllSuggestions();
    Suggestion getSuggestionById(Long id);
    Suggestion saveSuggestion(Suggestion suggestion);
    void deleteSuggestion(Long id);
}