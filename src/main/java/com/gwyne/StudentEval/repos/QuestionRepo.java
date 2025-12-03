package com.gwyne.StudentEval.repos;

import com.gwyne.StudentEval.models.Question;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuestionRepo extends JpaRepository<Question, String> {
    List<Question> findByQuestionnaireIdOrderByQuestionOrderAsc(String questionnaireId);
    Question findByQuestionnaireIdAndId(String questionnaireId, String questionId);
}
