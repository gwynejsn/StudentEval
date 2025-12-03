package com.gwyne.StudentEval.controllers.professor;

import com.gwyne.StudentEval.models.Course;
import com.gwyne.StudentEval.models.Professor;
import com.gwyne.StudentEval.security.UserDetailsImp;
import com.gwyne.StudentEval.services.professor.ProfessorCourseService;
import com.gwyne.StudentEval.services.professor.ProfessorEvaluationService;
import com.gwyne.StudentEval.services.professor.ProfessorStudentService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/professor")
public class ProfessorDashboardController {
    private final ProfessorCourseService professorCourseService;
    private final ProfessorStudentService professorStudentService;
    private final ProfessorEvaluationService professorEvaluationService;

    public ProfessorDashboardController(ProfessorCourseService professorCourseService, ProfessorStudentService professorStudentService, ProfessorEvaluationService professorEvaluationService) {
        this.professorCourseService = professorCourseService;
        this.professorStudentService = professorStudentService;
        this.professorEvaluationService = professorEvaluationService;
    }

    @GetMapping("/dashboard")
    public String professorDashboard(Model model, Authentication auth) {
        UserDetailsImp userDetails = (UserDetailsImp) auth.getPrincipal();
        Professor professor = userDetails.getPrincipal().getProfessor();
        List<Course> courses = professorCourseService.getAllCoursesTaughtByProfessor(professor.getId());
        model.addAttribute("professor", professor);
        model.addAttribute("totalStudents", professorStudentService.getCountOfStudentsTaughtByProfessor(professor.getId()));
        model.addAttribute("totalCourses", courses.size());
        model.addAttribute("courses", courses);
        model.addAttribute("averagePerCourse", professorEvaluationService.getAveragePerCourse(professor.getId()));

        return "professor/dashboard";
    }
}
