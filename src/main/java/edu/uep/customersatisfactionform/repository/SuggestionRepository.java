package edu.uep.customersatisfactionform.repository;

import edu.uep.customersatisfactionform.model.Suggestion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SuggestionRepository extends JpaRepository<Suggestion, Long> {
}