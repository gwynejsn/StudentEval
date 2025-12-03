package com.gwyne.StudentEval.repos;

import com.gwyne.StudentEval.models.Questionnaire;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionnaireRepo extends JpaRepository<Questionnaire, String> {
}
