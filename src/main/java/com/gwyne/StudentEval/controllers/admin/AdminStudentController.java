package com.gwyne.StudentEval.controllers.admin;

import com.gwyne.StudentEval.dtos.CourseAssignmentDTO;
import com.gwyne.StudentEval.exceptions.controllerExceptions.ResourceAlreadyExistException;
import com.gwyne.StudentEval.exceptions.controllerExceptions.ResourceNotFoundException;
import com.gwyne.StudentEval.exceptions.controllerExceptions.WrongDatatypeException;
import com.gwyne.StudentEval.models.Student;
import com.gwyne.StudentEval.dtos.StudentDTO;
import com.gwyne.StudentEval.utils.mapper.StudentMapper;
import com.gwyne.StudentEval.services.admin.AdminStudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Optional;

@Controller
@RequestMapping("admin/student")
public class AdminStudentController {

    private final AdminStudentService adminStudentService;

    public AdminStudentController(AdminStudentService adminStudentService) {
        this.adminStudentService = adminStudentService;
    }

    // Manage students page
    @GetMapping("/manage")
    public String manage(Model model) {
        model.addAttribute("students", adminStudentService.getAllStudents());
        return "admin/student/manage";
    }

    // GET Add student form
    @GetMapping("/add")
    public String getAddStudent(Model model) {
        model.addAttribute("studentDTO", new StudentDTO("","","","", LocalDate.now()));
        return "admin/student/add";
    }

    // POST Add student
    @PostMapping("/add")
    public String saveStudent(@ModelAttribute("studentDTO") StudentDTO studentDTO, Model model) {
        try {
            adminStudentService.saveStudent(StudentMapper.toEntity(studentDTO));
        } catch (ResourceAlreadyExistException | WrongDatatypeException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("studentDTO", studentDTO);
            return "admin/student/add";
        }
        return "redirect:/admin/student/manage";
    }

    // GET Delete student
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable("id") String id) {
        adminStudentService.deleteStudent(id);
        return "redirect:/admin/student/manage";
    }

    @PostMapping("/delete")
    public String deleteStudent(@RequestParam("studentId") String id, Model model) {
        try {
            adminStudentService.deleteStudent(id);
            model.addAttribute("message", "Student deleted successfully!");
        } catch (ResourceNotFoundException e) {
            model.addAttribute("error", "Student with ID " + id + " does not exist!");
        }

        // Set active tab to manual
        model.addAttribute("activeTab", "manual");

        // Reload students, courses, professors, semesters if needed
        model.addAttribute("students", adminStudentService.getAllStudents());
        // If you have assignmentDTO for enroll tab
        model.addAttribute("assignmentDTO", new CourseAssignmentDTO("", "", "", ""));

        return "admin/enroll"; // Return page directly
    }

    // GET Update student form
    @GetMapping("/update/{id}")
    public String getUpdateStudent(@PathVariable("id") String id, Model model) {
        Optional<Student> student = adminStudentService.getStudentById(id);
        if (student.isPresent()) {
            model.addAttribute("studentDTO", StudentMapper.toDTO(student.get()));
            return "admin/student/update";
        } else {
            return "error/data-not-found-error";
        }
    }

    // POST Update student
    @PostMapping("/update")
    public String updateStudent(@ModelAttribute("studentDTO") StudentDTO studentDTO, Model model) {
        try {
            adminStudentService.updateStudent(studentDTO);
        } catch (ResourceNotFoundException | ResourceAlreadyExistException | WrongDatatypeException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("studentDTO", studentDTO);
            return "admin/student/update";
        }
        return "redirect:/admin/student/manage";
    }

}
