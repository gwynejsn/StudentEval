package com.gwyne.StudentEval.services.student;

import com.gwyne.StudentEval.dtos.CompletedEvaluationDTO;
import com.gwyne.StudentEval.dtos.PendingEvaluation;
import com.gwyne.StudentEval.exceptions.controllerExceptions.ResourceNotFoundException;
import com.gwyne.StudentEval.models.RequiredEvaluation;
import com.gwyne.StudentEval.repos.CourseAssignmentRepo;
import com.gwyne.StudentEval.repos.RequiredEvaluationRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentRequiredEvaluationService {
    private RequiredEvaluationRepo requiredEvaluationRepo;
    private CourseAssignmentRepo courseAssignmentRepo;

    public StudentRequiredEvaluationService(RequiredEvaluationRepo requiredEvaluationRepo, CourseAssignmentRepo courseAssignmentRepo) {
        this.requiredEvaluationRepo = requiredEvaluationRepo;
        this.courseAssignmentRepo = courseAssignmentRepo;
    }

    public List<PendingEvaluation> getAllPendingEvaluations(String studentId) {
        return  courseAssignmentRepo.findAllPendingEvaluations(studentId);
    }

    public RequiredEvaluation getRequiredEvaluation(String requiredEvaluationId) {
        Optional<RequiredEvaluation> requiredEvaluation =  requiredEvaluationRepo.findById(requiredEvaluationId);
        if (!requiredEvaluation.isPresent()) {
            throw new ResourceNotFoundException("Required evaluation id not found!" + requiredEvaluationId);
        }
        return requiredEvaluation.get();
    }

    public void setRequiredEvaluationToCompleted(String requiredEvaluationId) {
        RequiredEvaluation requiredEvaluation = this.getRequiredEvaluation(requiredEvaluationId);
        requiredEvaluation.setCompleted(true);
        this.requiredEvaluationRepo.save(requiredEvaluation);
    }

    public List<CompletedEvaluationDTO> getAllCompletedEvaluation(String studentId) {
        return courseAssignmentRepo.findAllCompletedEvaluations(studentId);
    }

    public boolean isCompleted(String requiredEvaluationId) {
        return requiredEvaluationRepo.findById(requiredEvaluationId).get().isCompleted();
    }
}
