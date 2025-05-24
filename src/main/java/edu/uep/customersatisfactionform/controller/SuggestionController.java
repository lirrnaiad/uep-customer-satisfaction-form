package edu.uep.customersatisfactionform.controller;

import edu.uep.customersatisfactionform.model.Suggestion;
import edu.uep.customersatisfactionform.service.SuggestionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/suggestions")
public class SuggestionController {

    private final SuggestionService suggestionService;

    public SuggestionController(SuggestionService suggestionService) {
        this.suggestionService = suggestionService;
    }

    @GetMapping
    public List<Suggestion> getAllSuggestions() {
        return suggestionService.getAllSuggestions();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Suggestion> getSuggestionById(@PathVariable Long id) {
        Suggestion suggestion = suggestionService.getSuggestionById(id);
        return suggestion != null ? ResponseEntity.ok(suggestion) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public Suggestion createSuggestion(@RequestBody Suggestion suggestion) {
        return suggestionService.saveSuggestion(suggestion);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Suggestion> updateSuggestion(@PathVariable Long id, @RequestBody Suggestion suggestion) {
        Suggestion existingSuggestion = suggestionService.getSuggestionById(id);
        if (existingSuggestion == null) {
            return ResponseEntity.notFound().build();
        }
        suggestion.setSuggestionId(id);
        return ResponseEntity.ok(suggestionService.saveSuggestion(suggestion));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSuggestion(@PathVariable Long id) {
        suggestionService.deleteSuggestion(id);
        return ResponseEntity.noContent().build();
    }
}