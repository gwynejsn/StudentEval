package com.gwyne.StudentEval.services.admin;

import com.gwyne.StudentEval.models.*;
import com.gwyne.StudentEval.repos.CourseAssignmentRepo;
import com.gwyne.StudentEval.dtos.CourseAssignmentSummary;
import com.gwyne.StudentEval.exceptions.controllerExceptions.ResourceAlreadyExistException;
import com.gwyne.StudentEval.exceptions.controllerExceptions.ResourceNotFoundException;
import com.gwyne.StudentEval.repos.EvaluationAnswerRepo;
import com.gwyne.StudentEval.repos.EvaluationRepo;
import com.gwyne.StudentEval.repos.RequiredEvaluationRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@Transactional
public class AdminCourseAssignmentService {

    private final CourseAssignmentRepo courseAssignmentRepo;
    private final EvaluationRepo evaluationRepo;
    private final EvaluationAnswerRepo evaluationAnswerRepo;
    private final RequiredEvaluationRepo requiredEvaluationRepo;

    public AdminCourseAssignmentService(
            CourseAssignmentRepo courseAssignmentRepo,
            EvaluationRepo evaluationRepo,
            RequiredEvaluationRepo requiredEvaluationRepo,
            EvaluationAnswerRepo evaluationAnswerRepo
    ) {
        this.courseAssignmentRepo = courseAssignmentRepo;
        this.evaluationRepo = evaluationRepo;
        this.evaluationAnswerRepo = evaluationAnswerRepo;
        this.requiredEvaluationRepo = requiredEvaluationRepo;
    }

    public CourseAssignment addAssignment(CourseAssignment assignment) {
        if (courseAssignmentRepo.existsByCourseIdAndSemesterIdAndProfessorIdAndStudentId(
                assignment.getCourse().getId(),
                assignment.getSemester().getId(),
                assignment.getProfessor().getId(),
                assignment.getStudent().getId()
        )) {
            throw new ResourceAlreadyExistException("Assignment already exists");
        }
        return courseAssignmentRepo.save(assignment);
    }

    public List<CourseAssignmentSummary> getAllAssignmentsSummary(String semesterId) {
        return  courseAssignmentRepo.findCourseSummariesBySemesterId(semesterId);
    }

    public int getStudentCount() {
        return courseAssignmentRepo.findAllCourses().size();
    }

    public int getProfessorCount() {
        return courseAssignmentRepo.findAllCourses().size();
    }


    // DELETE
    public void deleteAssignment(String id) {
        if (!courseAssignmentRepo.existsById(id)) {
            throw new RuntimeException("Assignment not found");
        }
        courseAssignmentRepo.deleteById(id);
    }

    public void removeStudentFromAssignment(String courseId, String studentId) {
        courseAssignmentRepo.removeCourseAssignmentsByStudent_IdAndCourse_Id(studentId, courseId);
    }

    public void removeProfessorFromAssignment(String courseId, String professorId) {
        courseAssignmentRepo.removeCourseAssignmentsByProfessor_IdAndCourse_Id(professorId, courseId);
    }

    public boolean existsByCourseIdAndSemesterIdAndProfessorIdAndStudentId(String courseId, String semesterId, String professorId, String studentId) {
        return courseAssignmentRepo.existsByCourseIdAndSemesterIdAndProfessorIdAndStudentId(courseId, semesterId, professorId, studentId);
    }

    public List<Course> getAllCourses() {
        return courseAssignmentRepo.findAllCourses();
    }


    public CourseAssignment getAssignment(String courseAssignmentId) {
        System.out.println("courseAssignmentId: " + courseAssignmentId);
        Optional<CourseAssignment> courseAssignment = courseAssignmentRepo.findById(courseAssignmentId);
        if (!courseAssignment.isPresent()) {
            throw new ResourceNotFoundException("Course assignment not found");
        }
        return  courseAssignment.get();
    }

    public CourseAssignment getAssignment(String studentId, String courseId, String semesterId, String professorId) {
        Optional<CourseAssignment> courseAssignment = courseAssignmentRepo.findByStudent_IdAndCourse_IdAndSemester_IdAndProfessor_Id(studentId, courseId, semesterId, professorId);
        if (!courseAssignment.isPresent()) {
            throw new ResourceNotFoundException("Course assignment not found");
        }
        return  courseAssignment.get();
    }

    public List<CourseAssignment> getDistinctCourseAssignmentsBySemesterId(String id) {
        return  courseAssignmentRepo.findCourseAssignmentBySemester_Id(id);
    }

    public List<CourseAssignment> getDistinctCourseAssignmentsBySemesterIdAndCourseId(String semesterId, String courseId) {
        return  courseAssignmentRepo.findCourseAssignmentBySemester_IdAndCourse_Id(semesterId, courseId);
    }

    public Map<Professor, List<Student>> getProfessorStudentMap(String semesterId, String courseId) {

        List<CourseAssignment> courseAssignments =
                courseAssignmentRepo.findCourseAssignmentBySemester_IdAndCourse_Id(semesterId, courseId);

        Map<Professor, List<Student>> professorStudentMap = new HashMap<>();

        for (CourseAssignment ca : courseAssignments) {

            professorStudentMap
                    .computeIfAbsent(ca.getProfessor(), k -> new ArrayList<>())
                    .add(ca.getStudent());
        }

        return professorStudentMap;
    }

    // TODO: use service instead of directly accessing the repos
    public void deleteCourseAssignments(List<CourseAssignment> courseAssignments) {

        for (CourseAssignment ca :courseAssignments) {
            RequiredEvaluation required = ca.getRequiredEvaluation();

            if (required != null) {
                // Delete evaluation answers for this required evaluation
                List<Evaluation> evaluations = evaluationRepo.findAllByRequiredEvaluation_Id(required.getId());
                for (Evaluation e : evaluations) {
                    evaluationAnswerRepo.deleteAllByEvaluation_Id(e.getId());
                }

                // Delete evaluations
                evaluationRepo.deleteAll(evaluations);

                // Delete required evaluation
                requiredEvaluationRepo.delete(required);
            }

            // Delete course assignment
            courseAssignmentRepo.delete(ca);
        }
    }
}
