package com.gwyne.StudentEval.services.professor;

import com.gwyne.StudentEval.dtos.QuestionAnswerDTO;
import com.gwyne.StudentEval.models.EvaluationAnswer;
import com.gwyne.StudentEval.repos.EvaluationAnswerRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ProfessorEvaluationAnswerService {
    private final EvaluationAnswerRepo evaluationAnswerRepo;

    public ProfessorEvaluationAnswerService(EvaluationAnswerRepo evaluationAnswerRepo) {
        this.evaluationAnswerRepo = evaluationAnswerRepo;
    }

    public Map<String, List<QuestionAnswerDTO>> getAllEvaluationAnswer(String professorId, String courseId) {
        Map<String, List<QuestionAnswerDTO>> groupedByQuestion = evaluationAnswerRepo
                .findAllEvaluationAnswerByProfessorIdAndCourse(professorId, courseId).stream()
                .collect(Collectors.groupingBy(QuestionAnswerDTO::questionId));
        return groupedByQuestion;
    }
}
