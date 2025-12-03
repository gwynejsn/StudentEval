package com.gwyne.StudentEval.services.professor;

import com.gwyne.StudentEval.models.Course;
import com.gwyne.StudentEval.models.Professor;
import com.gwyne.StudentEval.repos.CourseRepo;
import com.gwyne.StudentEval.repos.EvaluationRepo;
import com.gwyne.StudentEval.repos.StudentRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProfessorCourseService {
    private final CourseRepo courseRepo;
    private final EvaluationRepo evaluationRepo;

    public ProfessorCourseService(CourseRepo courseRepo, EvaluationRepo evaluationRepo) {
        this.courseRepo = courseRepo;
        this.evaluationRepo = evaluationRepo;
    }

    public List<Course> getAllCoursesTaughtByProfessor(String professorId) {
        return courseRepo.findCoursesByProfessorId(professorId);
    }


}
