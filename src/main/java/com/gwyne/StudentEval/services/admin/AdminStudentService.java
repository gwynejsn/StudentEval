package com.gwyne.StudentEval.services.admin;

import com.gwyne.StudentEval.exceptions.controllerExceptions.ResourceAlreadyExistException;
import com.gwyne.StudentEval.exceptions.controllerExceptions.ResourceNotFoundException;
import com.gwyne.StudentEval.exceptions.controllerExceptions.WrongDatatypeException;
import com.gwyne.StudentEval.models.CourseAssignment;
import com.gwyne.StudentEval.models.Evaluation;
import com.gwyne.StudentEval.models.RequiredEvaluation;
import com.gwyne.StudentEval.models.Student;
import com.gwyne.StudentEval.dtos.StudentDTO;
import com.gwyne.StudentEval.repos.*;
import com.gwyne.StudentEval.security.Principal;
import com.gwyne.StudentEval.security.PrincipalRepo;
import com.gwyne.StudentEval.security.PrincipalService;
import com.gwyne.StudentEval.security.Role;
import com.gwyne.StudentEval.utils.StudentIdGenerator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AdminStudentService {
    private final StudentRepo studentRepo;
    private final StudentIdGenerator studentIdGenerator = new StudentIdGenerator();
    private final PrincipalService principalService;
    private final CourseAssignmentRepo courseAssignmentRepo;
    private final AdminCourseAssignmentService adminCourseAssignmentService;
    private final PrincipalRepo principalRepo;

    public AdminStudentService(
            StudentRepo studentRepo,
            PrincipalService principalService,
            CourseAssignmentRepo courseAssignmentRepo,
            AdminCourseAssignmentService adminCourseAssignmentService, PrincipalRepo principalRepo) {
        this.studentRepo = studentRepo;
        this.principalService = principalService;
        this.courseAssignmentRepo = courseAssignmentRepo;
        this.adminCourseAssignmentService = adminCourseAssignmentService;
        this.principalRepo = principalRepo;
    }

    @Transactional
    public void deleteStudent(String studentId) {
        if (!studentRepo.existsById(studentId)) {
            throw new ResourceNotFoundException("Student with id " + studentId + " not found");
        }
        List<CourseAssignment> assignments = courseAssignmentRepo.findByStudent_Id(studentId);
        adminCourseAssignmentService.deleteCourseAssignments(assignments);
        studentRepo.deleteById(studentId);
    }

    public List<Student> getAllStudents(){
        return studentRepo.findAll();
    }

    public Optional<Student> getStudentById(String id){
        return studentRepo.findById(id);
    }

    public Student updateStudent(StudentDTO studentDTO){
        Student student = this.getStudentById(studentDTO.id())
                .orElseThrow(() -> new ResourceNotFoundException("Student with id " + studentDTO.id() + " not found"));

        if (studentRepo.existsByEmailAndIdNot(studentDTO.email(), studentDTO.id())) {
            throw new ResourceAlreadyExistException("Student with email " + studentDTO.email() + " already exists");
        }

        boolean hasNoNumbers = studentDTO.firstName().matches("^[^0-9]*$") &&
                studentDTO.lastName().matches("^[^0-9]*$");
        if (!hasNoNumbers) {
            throw new WrongDatatypeException("Student name must not have a number");
        }

        if (studentDTO.firstName() != null) student.setFirstName(studentDTO.firstName());
        if (studentDTO.lastName() != null) student.setLastName(studentDTO.lastName());
        if (studentDTO.email() != null) {
            student.setEmail(studentDTO.email());
            // Update principal username
            Principal p = student.getPrincipal();
            p.setPrincipalUserName(studentDTO.email());
        }

        return studentRepo.save(student); // saves student and updates principal if managed
    }

    public Student saveStudent(Student student) {
        if (
            studentRepo.existsByEmail(student.getEmail()) ||
            principalRepo.existsPrincipalByPrincipalUserName(student.getEmail())
        ) {
            throw new ResourceAlreadyExistException("Student already exists");
        }
        boolean hasNoNumbers = student.getFirstName().matches("^[^0-9]*$") && student.getLastName().matches("^[^0-9]*$");
        if (!hasNoNumbers) {
            throw new WrongDatatypeException("Student name must not have a number");
        }
        if (student.getId() == null || student.getId().isBlank()) {
            String newId;
            do {
                newId = studentIdGenerator.generateId();
            } while (studentRepo.existsById(newId));

            student.setId(newId);
        }
        if (student.getEnrollmentDate() == null) {
            student.setEnrollmentDate(LocalDate.now());
        }
        // save principal default password is lastname.firstname
        Principal p = principalService.createPrincipal(student.getEmail(), student.getLastName().toLowerCase() + "." + student.getFirstName().toLowerCase(), Role.STUDENT);
        student.setPrincipal(p);

        return studentRepo.save(student);
    }
}
