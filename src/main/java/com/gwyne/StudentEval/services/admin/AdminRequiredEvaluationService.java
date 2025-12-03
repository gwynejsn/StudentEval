package com.gwyne.StudentEval.services.admin;

import com.gwyne.StudentEval.repos.RequiredEvaluationRepo;
import com.gwyne.StudentEval.models.CourseAssignment;
import com.gwyne.StudentEval.models.RequiredEvaluation;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AdminRequiredEvaluationService {
    private final RequiredEvaluationRepo requiredEvaluationRepo;

    public AdminRequiredEvaluationService(RequiredEvaluationRepo requiredEvaluationRepo) {
        this.requiredEvaluationRepo = requiredEvaluationRepo;
    }

    public RequiredEvaluation createRequiredEvaluation(CourseAssignment courseAssignment) {
        if (requiredEvaluationRepo.existsRequiredEvaluationByAssignment_Id(courseAssignment.getId()))
            return this.getRequiredEvaluationById(courseAssignment.getId());
        RequiredEvaluation requiredEvaluation = new RequiredEvaluation(false, courseAssignment);
        return requiredEvaluationRepo.save(requiredEvaluation);
    }

    public RequiredEvaluation getRequiredEvaluationById(String id) {
        return requiredEvaluationRepo.findById(id).orElse(null);
    }
    public RequiredEvaluation completeRequiredEvaluation(String id) {
        RequiredEvaluation requiredEvaluation = requiredEvaluationRepo.getById(id);
        requiredEvaluation.setCompleted(true);
        return requiredEvaluation;
    }
}
