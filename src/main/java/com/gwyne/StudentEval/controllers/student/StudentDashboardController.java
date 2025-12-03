package com.gwyne.StudentEval.controllers.student;

import com.gwyne.StudentEval.models.Student;
import com.gwyne.StudentEval.security.UserDetailsImp;
import com.gwyne.StudentEval.services.student.StudentCourseService;
import com.gwyne.StudentEval.services.student.StudentDashboardService;
import com.gwyne.StudentEval.services.student.StudentRequiredEvaluationService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/student")
public class StudentDashboardController {
    private final StudentDashboardService studentDashboardService;
    private final StudentCourseService studentCourseService;
    private final StudentRequiredEvaluationService studentRequiredEvaluationService;

    public StudentDashboardController(StudentDashboardService studentDashboardService, StudentCourseService studentCourseService, StudentRequiredEvaluationService studentRequiredEvaluationService) {
        this.studentDashboardService = studentDashboardService;
        this.studentCourseService = studentCourseService;
        this.studentRequiredEvaluationService = studentRequiredEvaluationService;
    }

    @GetMapping("/dashboard")
    public String getDashboard(Model model, Authentication auth) {
        System.out.println(auth.getAuthorities().stream().findFirst() + " is logged ");
        Student s = ((UserDetailsImp) auth.getPrincipal()).getStudent();
        model.addAttribute("student", s);
        model.addAttribute("courses", studentCourseService.getAllCourses(s.getId()));
        model.addAttribute("pendingEvaluations", studentRequiredEvaluationService.getAllPendingEvaluations(s.getId()));
        return "student/dashboard";
    }
}
