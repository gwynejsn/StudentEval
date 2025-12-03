package com.gwyne.StudentEval.services.admin;

import com.gwyne.StudentEval.repos.EvaluationPeriodRepo;
import com.gwyne.StudentEval.models.EvaluationPeriod;
import com.gwyne.StudentEval.models.RequiredEvaluation;
import com.gwyne.StudentEval.exceptions.controllerExceptions.ResourceNotFoundException;
import com.gwyne.StudentEval.models.Semester;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AdminEvaluationPeriodService {
    private final EvaluationPeriodRepo evaluationPeriodRepo;
    private final AdminCourseAssignmentService adminCourseAssignmentService;
    private final AdminRequiredEvaluationService adminRequiredEvaluationService;
    private static final Logger logger = LoggerFactory.getLogger(AdminEvaluationPeriodService.class);

    public AdminEvaluationPeriodService(EvaluationPeriodRepo evaluationPeriodRepo, AdminCourseAssignmentService adminCourseAssignmentService, AdminRequiredEvaluationService adminRequiredEvaluationService) {
        this.evaluationPeriodRepo = evaluationPeriodRepo;
        this.adminCourseAssignmentService = adminCourseAssignmentService;
        this.adminRequiredEvaluationService = adminRequiredEvaluationService;
    }

    public EvaluationPeriod createEvaluationPeriod(Semester semester) {
        return this.evaluationPeriodRepo.save(new EvaluationPeriod(semester, false, null, null));
    }

    public void deleteBySemesterId(String id) {
        this.evaluationPeriodRepo.deleteBySemesterId(id);
    }

    public void  toggleEvaluationPeriodBySemesterId(String semesterId) {
        System.out.println("debug evaluation period toggle by " + semesterId);
        Optional<EvaluationPeriod> evaluationPeriod = this.evaluationPeriodRepo.findBySemester_Id(semesterId);
        if (!evaluationPeriod.isPresent()) {
            throw new ResourceNotFoundException(semesterId + " evaluation period does not exist");
        } else if (evaluationPeriod.get().isOpen()){
            this.closeEvaluationPeriodBySemesterId(semesterId);
        } else {
            this.openEvaluationPeriodBySemesterId(semesterId);
        }
    }

    public void openEvaluationPeriodBySemesterId(String id) {
        // update evaluation period
        evaluationPeriodRepo.openAllBySemester_Id(id, LocalDateTime.now());
        // create required evaluation
        adminCourseAssignmentService.getDistinctCourseAssignmentsBySemesterId(id)
                .forEach(courseAssignment -> {
                    RequiredEvaluation saved = adminRequiredEvaluationService.createRequiredEvaluation(courseAssignment);
                    logger.info("\nCreated required evaluation {}", saved);
                });
    }

    public void closeEvaluationPeriodBySemesterId(String id) {
        evaluationPeriodRepo.closeAllBySemester_Id(id, LocalDateTime.now());
    }

    public List<EvaluationPeriod> getAllEvaluationPeriods() {
        return evaluationPeriodRepo.findAll();
    }

}
