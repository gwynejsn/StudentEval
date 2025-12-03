package com.gwyne.StudentEval.repos;

import com.gwyne.StudentEval.dtos.CourseAverage;
import com.gwyne.StudentEval.models.Evaluation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface EvaluationRepo extends JpaRepository<Evaluation, String> {

    @Query("""
        SELECT new com.gwyne.StudentEval.dtos.CourseAverage(ca.course.id, AVG(ea.score)) 
        FROM EvaluationAnswer ea
        JOIN ea.evaluation e
        JOIN e.requiredEvaluation re
        JOIN re.assignment ca
        WHERE ca.professor.id = :professorId
        GROUP BY ca.course.id
    """)
    List<CourseAverage> averageScoreByProfessorGroupedByCourse(@Param("professorId") String professorId);


    List<Evaluation> findAllByRequiredEvaluation_Id(String id);
}
