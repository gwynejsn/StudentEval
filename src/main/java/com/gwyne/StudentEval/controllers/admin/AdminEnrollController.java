package com.gwyne.StudentEval.controllers.admin;

import com.gwyne.StudentEval.exceptions.controllerExceptions.ResourceNotFoundException;
import com.gwyne.StudentEval.services.admin.AdminEnrollService;
import com.gwyne.StudentEval.services.admin.AdminCourseService;
import com.gwyne.StudentEval.dtos.CourseAssignmentDTO;
import com.gwyne.StudentEval.exceptions.controllerExceptions.ResourceAlreadyExistException;
import com.gwyne.StudentEval.services.admin.AdminProfessorService;
import com.gwyne.StudentEval.services.admin.AdminSemesterService;
import com.gwyne.StudentEval.services.admin.AdminStudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("admin/enroll")
public class AdminEnrollController {

    private final AdminEnrollService adminEnrollService;
    private final AdminCourseService adminCourseService;
    private final AdminProfessorService adminProfessorService;
    private final AdminSemesterService adminSemesterService;
    private final AdminStudentService adminStudentService;

    public AdminEnrollController(AdminEnrollService adminEnrollService, AdminCourseService adminCourseService, AdminProfessorService adminProfessorService, AdminSemesterService adminSemesterService, AdminStudentService adminStudentService) {
        this.adminEnrollService = adminEnrollService;
        this.adminCourseService = adminCourseService;
        this.adminProfessorService = adminProfessorService;
        this.adminSemesterService = adminSemesterService;
        this.adminStudentService = adminStudentService;
    }

       // Show the enrollment form
    @GetMapping()
    public String showEnrollForm(@RequestParam(value = "tab", required = false) String tab, Model model) {
        model.addAttribute("courses", adminCourseService.getAllCourses());
        model.addAttribute("students", adminStudentService.getAllStudents());
        model.addAttribute("professors", adminProfessorService.getAllProfessors());
        model.addAttribute("semesters", adminSemesterService.getAllSemesters());
        model.addAttribute("activeTab", tab != null ? tab : "enroll");
        model.addAttribute("assignmentDTO", new CourseAssignmentDTO("", "", "", ""));
        return "admin/enroll";
    }


    // Handle form submission
    @PostMapping()
    public String enrollStudent(@ModelAttribute("assignmentDTO") CourseAssignmentDTO dto, Model model) {
        try {
            adminEnrollService.enroll(dto);
        } catch (ResourceAlreadyExistException | ResourceNotFoundException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("courses", adminCourseService.getAllCourses());
            model.addAttribute("students", adminStudentService.getAllStudents());
            model.addAttribute("professors", adminProfessorService.getAllProfessors());
            model.addAttribute("semesters", adminSemesterService.getAllSemesters());
            return "admin/enroll";
        }
        return "redirect:/admin/course/manage?tab=assignments&semesterId=" + dto.semesterId();
    }

    // Manual enrollment
    @PostMapping("/manual")
    public String enrollManually(
            @RequestParam String studentId,
            @RequestParam String courseId,
            @RequestParam String professorId,
            @RequestParam String semesterId,
            Model model
    ) {
        CourseAssignmentDTO dto = new CourseAssignmentDTO(courseId, semesterId, professorId, studentId);
        try {
            adminEnrollService.enroll(dto);
            System.out.println("debug sucessss");
            return "redirect:/admin/course/manage?semesterId=" + dto.semesterId();
        } catch (ResourceAlreadyExistException | ResourceNotFoundException e) {
            System.out.println("debug faillureeeee");
            model.addAttribute("error", e.getMessage());
            model.addAttribute("activeTab", "manual");
            model.addAttribute("courses", adminCourseService.getAllCourses());
            model.addAttribute("students", adminStudentService.getAllStudents());
            model.addAttribute("professors", adminProfessorService.getAllProfessors());
            model.addAttribute("semesters", adminSemesterService.getAllSemesters());
            model.addAttribute("assignmentDTO", new CourseAssignmentDTO("", "", "", ""));
            return "admin/enroll";
        }
    }
}
