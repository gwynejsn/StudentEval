package com.gwyne.StudentEval.services.admin;

import com.gwyne.StudentEval.dtos.AdminDashboardCounts;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AdminDashboardService {
    private final AdminStudentService adminStudentService;
    private final AdminProfessorService adminProfessorService;
    private final AdminCourseService adminCourseService;

    public AdminDashboardService(AdminStudentService adminStudentService, AdminProfessorService adminProfessorService, AdminCourseService adminCourseService) {
        this.adminStudentService = adminStudentService;
        this.adminProfessorService = adminProfessorService;
        this.adminCourseService = adminCourseService;
    }

    public AdminDashboardCounts getCounts() {
        return new AdminDashboardCounts(
                this.adminStudentService.getAllStudents().stream().count(),
                this.adminProfessorService.getAllProfessors().stream().count(),
                this.adminCourseService.getAllCourses().stream().count()
        );
    }
}
