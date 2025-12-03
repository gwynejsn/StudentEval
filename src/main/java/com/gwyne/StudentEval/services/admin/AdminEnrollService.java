package com.gwyne.StudentEval.services.admin;

import com.gwyne.StudentEval.exceptions.controllerExceptions.ResourceAlreadyExistException;
import com.gwyne.StudentEval.models.Course;
import com.gwyne.StudentEval.models.CourseAssignment;
import com.gwyne.StudentEval.dtos.CourseAssignmentDTO;
import com.gwyne.StudentEval.exceptions.controllerExceptions.ResourceNotFoundException;
import com.gwyne.StudentEval.models.Professor;
import com.gwyne.StudentEval.models.Semester;
import com.gwyne.StudentEval.models.Student;
import com.gwyne.StudentEval.repos.CourseAssignmentRepo;
import com.gwyne.StudentEval.security.PrincipalService;
import com.gwyne.StudentEval.security.Role;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AdminEnrollService {

    private final AdminCourseAssignmentService adminCourseAssignmentService;
    private final AdminCourseService adminCourseService;
    private final AdminProfessorService adminProfessorService;
    private final AdminSemesterService adminSemesterService;
    private final AdminStudentService adminStudentService;
    private final CourseAssignmentRepo courseAssignmentRepo;

    public AdminEnrollService(AdminCourseAssignmentService adminCourseAssignmentService, AdminCourseService adminCourseService, AdminProfessorService adminProfessorService, AdminSemesterService adminSemesterService, AdminStudentService adminStudentService, CourseAssignmentRepo courseAssignmentRepo) {
        this.adminCourseAssignmentService = adminCourseAssignmentService;
        this.adminCourseService = adminCourseService;
        this.adminProfessorService = adminProfessorService;
        this.adminSemesterService = adminSemesterService;
        this.adminStudentService = adminStudentService;
        this.courseAssignmentRepo = courseAssignmentRepo;
    }

    public void enroll(CourseAssignmentDTO dto) {
        // Validate course, semester, professor, student exist
        Course course = adminCourseService.getCourseById(dto.courseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));
        Semester semester = adminSemesterService.getSemesterById(dto.semesterId())
                .orElseThrow(() -> new ResourceNotFoundException("Semester not found"));
        Professor professor = adminProfessorService.getProfessorById(dto.professorId())
                .orElseThrow(() -> new ResourceNotFoundException("Professor not found"));
        Student student = adminStudentService.getStudentById(dto.studentId())
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        if (courseAssignmentRepo.existsByCourseIdAndSemesterIdAndProfessorIdAndStudentId(course.getId(), semester.getId(), professor.getId(), student.getId())) {
            throw new ResourceAlreadyExistException("enrollment already exists");
        }

        // Create new assignment
        CourseAssignment assignment = new CourseAssignment();
        assignment.setCourse(course);
        assignment.setSemester(semester);
        assignment.setProfessor(professor);
        assignment.setStudent(student);

        // add assignment
        adminCourseAssignmentService.addAssignment(assignment);
    }
}
