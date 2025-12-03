package com.gwyne.StudentEval.repos;

import com.gwyne.StudentEval.models.RequiredEvaluation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface RequiredEvaluationRepo extends JpaRepository<RequiredEvaluation, String> {
    public Boolean existsRequiredEvaluationByAssignment_Id(String assignment);

    @Query("""
        SELECT re FROM RequiredEvaluation re
        WHERE re.assignment.student.id = :studentId
    """)
    List<RequiredEvaluation> findRequiredEvaluationsByStudentId(String studentId);
}
