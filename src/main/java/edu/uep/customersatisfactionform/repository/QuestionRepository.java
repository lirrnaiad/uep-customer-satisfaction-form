package edu.uep.customersatisfactionform.repository;

import edu.uep.customersatisfactionform.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionRepository extends JpaRepository<Question, Long> {
}