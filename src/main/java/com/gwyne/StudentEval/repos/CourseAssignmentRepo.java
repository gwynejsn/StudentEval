package com.gwyne.StudentEval.repos;

import com.gwyne.StudentEval.dtos.CompletedEvaluationDTO;
import com.gwyne.StudentEval.dtos.CourseAssignmentSummary;
import com.gwyne.StudentEval.dtos.PendingEvaluation;
import com.gwyne.StudentEval.models.Course;
import com.gwyne.StudentEval.models.CourseAssignment;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CourseAssignmentRepo extends CrudRepository<CourseAssignment, String> {
    boolean existsByCourseIdAndSemesterIdAndProfessorIdAndStudentId(String courseId, String semesterId, String professorId, String studentId);

    @Query("""
       SELECT new com.gwyne.StudentEval.dtos.CourseAssignmentSummary(
           ca.course.id,
           ca.course.name,
           ca.course.credits,
           COUNT(DISTINCT ca.student.id),
           COUNT(DISTINCT ca.professor.id)
       )
       FROM CourseAssignment ca
       WHERE ca.semester.id = :semesterId
       GROUP BY ca.course.id, ca.course.name, ca.course.credits
       """)
    List<CourseAssignmentSummary> findCourseSummariesBySemesterId(@Param("semesterId") String semesterId);

    List<CourseAssignment> findCourseAssignmentBySemester_Id(String semesterId);

    @Query("SELECT DISTINCT ca.course FROM CourseAssignment ca")
    List<Course> findAllCourses();


    void removeCourseAssignmentsByStudent_IdAndCourse_Id(String studentId, String courseId);

    void removeCourseAssignmentsByProfessor_IdAndCourse_Id(String professorId, String courseId);

    List<CourseAssignment> findCourseAssignmentBySemester_IdAndCourse_Id(String semesterId, String courseId);

    @Query("""
        SELECT new com.gwyne.StudentEval.dtos.PendingEvaluation(
            CONCAT(ca.professor.firstName, ' ', ca.professor.lastName),
            ca.professor.email,
            ca.professor.id,
            ca.course.id,
            ca.course.name,
            ca.semester.schoolYear,
            ca.semester.term,
            re
        )
        FROM CourseAssignment ca
        LEFT JOIN ca.requiredEvaluation re
        LEFT JOIN EvaluationPeriod ep ON ep.semester.id = ca.semester.id
        WHERE ca.student.id = :studentId
          AND re.completed = false
          AND ep.open = true 
    """)
    List<PendingEvaluation> findAllPendingEvaluations(String studentId);

    List<CourseAssignment> findByStudent_Id(String studentId);

    List<CourseAssignment> findByProfessor_Id(String professorId);

    List<CourseAssignment> findByCourse_Id(String courseId);

    List<CourseAssignment> findBySemester_Id(String semesterId);

    Optional<CourseAssignment> findByStudent_IdAndCourse_IdAndSemester_IdAndProfessor_Id(String studentId, String courseId, String semesterId, String professorId);
    @Query("""
        SELECT new com.gwyne.StudentEval.dtos.CompletedEvaluationDTO(
            re.id,
            c.name,
            CONCAT(p.firstName, ' ', p.lastName),
            s.schoolYear,
            s.term
        )
        FROM RequiredEvaluation re
        JOIN re.assignment ca
        JOIN ca.course c
        JOIN ca.professor p
        JOIN ca.semester s
        WHERE ca.student.id = :studentId
          AND re.completed = true
    """)
    List<CompletedEvaluationDTO> findAllCompletedEvaluations(@Param("studentId") String studentId);
}
