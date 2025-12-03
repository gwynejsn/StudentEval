package com.gwyne.StudentEval.services.admin;

import com.gwyne.StudentEval.exceptions.controllerExceptions.WrongDatatypeException;
import com.gwyne.StudentEval.models.CourseAssignment;
import com.gwyne.StudentEval.models.Semester;
import com.gwyne.StudentEval.repos.CourseAssignmentRepo;
import com.gwyne.StudentEval.repos.SemesterRepo;
import com.gwyne.StudentEval.exceptions.controllerExceptions.ResourceAlreadyExistException;
import com.gwyne.StudentEval.exceptions.controllerExceptions.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AdminSemesterService {

    private final SemesterRepo semesterRepo;
    private final AdminEvaluationPeriodService adminEvaluationPeriodService;
    private final CourseAssignmentRepo courseAssignmentRepo;
    private final AdminCourseAssignmentService adminCourseAssignmentService;

    public AdminSemesterService(
            SemesterRepo semesterRepo,
            AdminEvaluationPeriodService adminEvaluationPeriodService,
            CourseAssignmentRepo courseAssignmentRepo,
            AdminCourseAssignmentService adminCourseAssignmentService
    ) {
        this.semesterRepo = semesterRepo;
        this.adminEvaluationPeriodService = adminEvaluationPeriodService;
        this.courseAssignmentRepo = courseAssignmentRepo;
        this.adminCourseAssignmentService = adminCourseAssignmentService;
    }

    // GET ALL SEMESTERS
    public List<Semester> getAllSemesters() {
        return semesterRepo.findAll();
    }

    // GET SEMESTER BY ID
    public Optional<Semester> getSemesterById(String id) {
        return semesterRepo.findById(id);
    }

    // SAVE SEMESTER
    public Semester saveSemester(Semester semester) {
        boolean isSchoolYearValid = semester.getSchoolYear().matches("^\\d{4}-\\d{4}$");
        if (!isSchoolYearValid) {
            throw new WrongDatatypeException("Invalid semester school year. Follow YYYY-YYYY format");
        }
        // check for duplicate by schoolYear + term
        if (semesterRepo.existsBySchoolYearAndTerm(semester.getSchoolYear(), semester.getTerm())) {
            throw new ResourceAlreadyExistException(
                    "Semester already exists for year " + semester.getSchoolYear() + " and term " + semester.getTerm()
            );
        }
        // create evaluation period
        Semester savedSemester = semesterRepo.save(semester);
        adminEvaluationPeriodService.createEvaluationPeriod(savedSemester);

        return savedSemester;
    }

    // UPDATE SEMESTER
    public Semester updateSemester(Semester semester) {
        boolean isSchoolYearValid = semester.getSchoolYear().matches("^\\d{4}-\\d{4}$");
        if (!isSchoolYearValid) {
            throw new WrongDatatypeException("Invalid semester school year. Follow YYYY-YYYY format");
        }
        // check for duplicate by schoolYear + term
        if (semesterRepo.existsBySchoolYearAndTerm(semester.getSchoolYear(), semester.getTerm())) {
            throw new ResourceAlreadyExistException(
                    "Semester already exists for year " + semester.getSchoolYear() + " and term " + semester.getTerm()
            );
        }
        if (!semesterRepo.existsById(semester.getId())) {
            throw new ResourceNotFoundException("Semester not found with ID: " + semester.getId());
        }
        return semesterRepo.save(semester);
    }

    // DELETE SEMESTER
    public void deleteSemester(String semesterId) {
        if (!semesterRepo.existsById(semesterId)) {
            throw new ResourceNotFoundException("Semester not found with ID: " + semesterId);
        }
        List<CourseAssignment> assignments = courseAssignmentRepo.findBySemester_Id(semesterId);
        adminCourseAssignmentService.deleteCourseAssignments(assignments);
        adminEvaluationPeriodService.deleteBySemesterId(semesterId);
        semesterRepo.deleteById(semesterId);
    }
}
