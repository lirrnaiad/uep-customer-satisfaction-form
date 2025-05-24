package edu.uep.customersatisfactionform.repository;

import edu.uep.customersatisfactionform.model.FeedbackEntry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FeedbackEntryRepository extends JpaRepository<FeedbackEntry, Long> {
}