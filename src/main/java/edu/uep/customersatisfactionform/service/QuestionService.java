package edu.uep.customersatisfactionform.service;

import edu.uep.customersatisfactionform.model.Question;
import java.util.List;

public interface QuestionService {
    List<Question> getAllQuestions();
    Question getQuestionById(Long id);
    Question saveQuestion(Question question);
    void deleteQuestion(Long id);
}