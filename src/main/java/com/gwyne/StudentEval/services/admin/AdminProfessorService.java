package com.gwyne.StudentEval.services.admin;

import com.gwyne.StudentEval.exceptions.controllerExceptions.ResourceAlreadyExistException;
import com.gwyne.StudentEval.exceptions.controllerExceptions.ResourceNotFoundException;
import com.gwyne.StudentEval.exceptions.controllerExceptions.WrongDatatypeException;
import com.gwyne.StudentEval.models.CourseAssignment;
import com.gwyne.StudentEval.models.Evaluation;
import com.gwyne.StudentEval.models.Professor;
import com.gwyne.StudentEval.dtos.ProfessorDTO;
import com.gwyne.StudentEval.models.RequiredEvaluation;
import com.gwyne.StudentEval.repos.*;
import com.gwyne.StudentEval.security.Principal;
import com.gwyne.StudentEval.security.PrincipalRepo;
import com.gwyne.StudentEval.security.PrincipalService;
import com.gwyne.StudentEval.security.Role;
import com.gwyne.StudentEval.utils.ProfessorIdGenerator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AdminProfessorService {

    private final ProfessorRepo profRepo;
    private final ProfessorIdGenerator profIdGen = new ProfessorIdGenerator();
    private final PrincipalService principalService;
    private final CourseAssignmentRepo courseAssignmentRepo;
    private final AdminCourseAssignmentService adminCourseAssignmentService;
    private final ProfessorRepo professorRepo;
    private final PrincipalRepo principalRepo;

    public AdminProfessorService(
            ProfessorRepo profRepo,
            PrincipalService principalService,
            CourseAssignmentRepo courseAssignmentRepo,
            AdminCourseAssignmentService adminCourseAssignmentService,
            ProfessorRepo professorRepo,
            PrincipalRepo principalRepo
    ) {
        this.profRepo = profRepo;
        this.principalService = principalService;
        this.courseAssignmentRepo = courseAssignmentRepo;
        this.adminCourseAssignmentService = adminCourseAssignmentService;
        this.professorRepo = professorRepo;
        this.principalRepo = principalRepo;
    }

    // GET ALL PROFESSORS
    public List<Professor> getAllProfessors() {
        return profRepo.findAll();
    }

    // GET PROFESSOR BY ID
    public Optional<Professor> getProfessorById(String id) {
        return profRepo.findById(id);
    }

    // SAVE PROFESSOR
    public Professor saveProfessor(Professor professor) {
        if (professorRepo.existsByEmail(professor.getEmail()) ||
                principalRepo.existsPrincipalByPrincipalUserName(professor.getEmail())) {
            throw new ResourceAlreadyExistException("Professor already exists");
        }
        boolean hasNoNumbers = professor.getFirstName().matches("^[^0-9]*$") && professor.getLastName().matches("^[^0-9]*$");
        if (!hasNoNumbers) {
            throw new WrongDatatypeException("Professor name must not have a number");
        }
        // Generate ID if not present
        if (professor.getId() == null || professor.getId().isBlank()) {
            String newId;
            do {
                newId = profIdGen.generateId();
            } while (profRepo.existsById(newId));
            professor.setId(newId);
        } else {
            // Only check existence if ID is provided
            if (profRepo.existsById(professor.getId())) {
                throw new ResourceAlreadyExistException("Professor already exists");
            }
        }

        // Generate default email if not provided
        if (professor.getEmail() == null || professor.getEmail().isBlank()) {
            String email = professor.getFirstName().toLowerCase() + "." +
                    professor.getLastName().toLowerCase() + "@edu.ph";
            professor.setEmail(email);
        }

        // Save principal
        Principal p = principalService.createPrincipal(
                professor.getEmail(),
                professor.getLastName() + "." + professor.getFirstName(),
                Role.PROFESSOR
        );
        professor.setPrincipal(p);

        return profRepo.save(professor);
    }

    // UPDATE PROFESSOR
    public Professor updateProfessor(ProfessorDTO dto) {
        // Fetch existing professor
        Professor professor = profRepo.findById(dto.id())
                .orElseThrow(() -> new ResourceNotFoundException("Professor not found with ID: " + dto.id()));

        // Check if email is already used by another professor
        if (profRepo.existsByEmailAndIdNot(dto.email(), dto.id())) {
            throw new ResourceAlreadyExistException("Professor with email " + dto.email() + " already exists");
        }

        // Validate that names do not contain numbers
        boolean hasNoNumbers = dto.firstName().matches("^[^0-9]*$") &&
                dto.lastName().matches("^[^0-9]*$");
        if (!hasNoNumbers) {
            throw new WrongDatatypeException("Professor name must not have a number");
        }

        // Update professor fields if provided
        if (dto.firstName() != null) professor.setFirstName(dto.firstName());
        if (dto.lastName() != null) professor.setLastName(dto.lastName());
        if (dto.department() != null) professor.setDepartment(dto.department());
        if (dto.email() != null) {
            professor.setEmail(dto.email());
            // Update the linked principal username
            Principal p = professor.getPrincipal();
            p.setPrincipalUserName(dto.email());
        }

        // Save professor (and update principal if managed by JPA)
        return profRepo.save(professor);
    }

    // DELETE PROFESSOR
    public void deleteProfessor(String professorId) {
        if (!profRepo.existsById(professorId)) {
            throw new ResourceNotFoundException("Professor not found with ID: " + professorId);
        }
        List<CourseAssignment> assignments = courseAssignmentRepo.findByProfessor_Id(professorId);
        adminCourseAssignmentService.deleteCourseAssignments(assignments);
        profRepo.deleteById(professorId);
    }
}
