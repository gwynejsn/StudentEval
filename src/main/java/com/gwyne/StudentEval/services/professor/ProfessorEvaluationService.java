package com.gwyne.StudentEval.services.professor;

import com.gwyne.StudentEval.dtos.CourseAverage;
import com.gwyne.StudentEval.repos.EvaluationRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ProfessorEvaluationService {
    private final EvaluationRepo evaluationRepo;

    public ProfessorEvaluationService(EvaluationRepo evaluationRepo) {
        this.evaluationRepo = evaluationRepo;
    }

    public List<CourseAverage> getAveragePerCourse(String professorId) {
        return evaluationRepo.averageScoreByProfessorGroupedByCourse(professorId);
    }
}