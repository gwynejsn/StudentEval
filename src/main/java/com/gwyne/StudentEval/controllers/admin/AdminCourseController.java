package com.gwyne.StudentEval.controllers.admin;

import com.gwyne.StudentEval.models.Course;
import com.gwyne.StudentEval.services.admin.AdminCourseService;
import com.gwyne.StudentEval.models.CourseAssignment;
import com.gwyne.StudentEval.services.admin.AdminCourseAssignmentService;
import com.gwyne.StudentEval.dtos.CourseAssignmentSummary;
import com.gwyne.StudentEval.exceptions.controllerExceptions.ResourceAlreadyExistException;
import com.gwyne.StudentEval.exceptions.controllerExceptions.ResourceNotFoundException;
import com.gwyne.StudentEval.models.Professor;
import com.gwyne.StudentEval.services.admin.AdminProfessorService;
import com.gwyne.StudentEval.models.Semester;
import com.gwyne.StudentEval.services.admin.AdminSemesterService;
import com.gwyne.StudentEval.models.Student;
import com.gwyne.StudentEval.services.admin.AdminStudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
@RequestMapping("/admin/course")
public class AdminCourseController {

    private final AdminCourseService adminCourseService;
    private final AdminStudentService adminStudentService;
    private final AdminProfessorService adminProfessorService;
    private final AdminSemesterService adminSemesterService;
    private final AdminCourseAssignmentService adminCourseAssignmentService;

    public AdminCourseController(AdminCourseService adminCourseService, AdminStudentService adminStudentService, AdminProfessorService adminProfessorService, AdminSemesterService adminSemesterService, AdminCourseAssignmentService adminCourseAssignmentService) {
        this.adminCourseService = adminCourseService;
        this.adminStudentService = adminStudentService;
        this.adminProfessorService = adminProfessorService;
        this.adminSemesterService = adminSemesterService;
        this.adminCourseAssignmentService = adminCourseAssignmentService;
    }

    @GetMapping("/manage")
    public String manageCourses(
            @RequestParam(required = false) String semesterId,
            @RequestParam(required = false, defaultValue = "all") String tab,
            Model model
    ) {
        List<Course> courses = adminCourseService.getAllCourses();
        model.addAttribute("courses", courses);

        List<Semester> semesters = adminSemesterService.getAllSemesters();
        model.addAttribute("semesters", semesters);

        List<CourseAssignmentSummary> courseAssignmentSummaries = adminCourseAssignmentService.getAllAssignmentsSummary(semesterId);


        model.addAttribute("courseAssignmentSummaries", courseAssignmentSummaries);

        model.addAttribute("selectedSemesterId", semesterId);
        model.addAttribute("activeTab", tab);
        return "admin/course/manage";
    }


    // GET Add course form
    @GetMapping("/add")
    public String getAddCourse(Model model) {
        model.addAttribute("course", new Course());
        model.addAttribute("", adminStudentService.getAllStudents());
        return "admin/course/add";
    }

    // POST Add course
    @PostMapping("/add")
    public String addCourse(@ModelAttribute("course") Course course, Model model) {
        try {
            adminCourseService.addCourse(course);
        } catch (ResourceAlreadyExistException e) {
            model.addAttribute("error", "Course already exists or invalid data.");
            model.addAttribute("course", course);
            return "admin/course/add";
        }
        return "redirect:/admin/course/manage";
    }

    // GET Update course form
    @GetMapping("/update/{id}")
    public String getUpdateCourse(@PathVariable String id, Model model) {
        Course course = adminCourseService.getCourseById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));
        model.addAttribute("course", course);
        return "admin/course/update";
    }

    // POST Update course
    @PostMapping("/update")
    public String updateCourse(@ModelAttribute("course") Course course) {
        adminCourseService.updateCourse(course);
        return "redirect:/admin/course/manage";
    }

    // GET Delete course
    @GetMapping("/delete/{id}")
    public String deleteCourse(@PathVariable String id) {
        adminCourseService.deleteCourse(id);
        return "redirect:/admin/course/manage";
    }

    @GetMapping("/{courseId}/semester/{semesterId}/members")
    public String getCourseMembers(@PathVariable String courseId, @PathVariable String semesterId, Model model) {
        Optional<Course> course = adminCourseService.getCourseById(courseId);
        if (!course.isPresent()) {
            throw new ResourceNotFoundException("Course not found");
        }
        Map<Professor, List<Student>> professorStudentMap = adminCourseAssignmentService.getProfessorStudentMap(semesterId, courseId);
        if (professorStudentMap == null) {
            professorStudentMap = new HashMap<>();
        } else {
            System.out.println("ProfessorStudentMap is good " + professorStudentMap);
        }
        model.addAttribute("professorStudentMap", professorStudentMap);
        model.addAttribute("course", course.get());
        model.addAttribute("semesterId", semesterId);

        return "admin/course/members";
    }

    @PostMapping("/{courseId}/member/student/{studentId}/remove")
    public String removeStudentFromCourseMembers(
            Model model,
            @PathVariable("studentId") String studentId,
            @PathVariable("courseId") String courseId,
            @RequestParam("semesterId") String semesterId,
            @RequestParam("professorId") String professorId
    ) {
        CourseAssignment assignment = adminCourseAssignmentService.getAssignment(studentId, courseId, semesterId, professorId);
        adminCourseAssignmentService.deleteCourseAssignments(List.of(assignment));
        return "redirect:/admin/course/"+ courseId +"/semester/" + semesterId + "/members";
    }
}
