package com.gwyne.StudentEval.repos;

import com.gwyne.StudentEval.dtos.QuestionAnswerDTO;
import com.gwyne.StudentEval.models.EvaluationAnswer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

public interface EvaluationAnswerRepo extends JpaRepository<EvaluationAnswer, String> {
    void deleteAllByEvaluation_Id(String id);

    @Query("""
    SELECT new com.gwyne.StudentEval.dtos.QuestionAnswerDTO(
        q.id,
        q.questionText,
        ea.score,
        ea.comment,
        s.id
    )
    FROM EvaluationAnswer ea
    JOIN ea.evaluation e
    JOIN e.requiredEvaluation re
    JOIN re.assignment ca
    JOIN ca.student s
    JOIN ea.question q
    WHERE ca.professor.id = :professorId AND ca.course.id = :courseId
""")
    List<QuestionAnswerDTO> findAllEvaluationAnswerByProfessorIdAndCourse(@RequestParam("professorId") String professorId, @RequestParam("courseId") String courseId);

}
