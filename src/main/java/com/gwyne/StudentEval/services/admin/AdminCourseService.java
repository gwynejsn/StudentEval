package com.gwyne.StudentEval.services.admin;

import com.gwyne.StudentEval.models.CourseAssignment;
import com.gwyne.StudentEval.repos.CourseAssignmentRepo;
import com.gwyne.StudentEval.repos.CourseRepo;
import com.gwyne.StudentEval.exceptions.controllerExceptions.ResourceAlreadyExistException;
import com.gwyne.StudentEval.exceptions.controllerExceptions.ResourceNotFoundException;
import com.gwyne.StudentEval.models.Course;
import com.gwyne.StudentEval.repos.ProfessorRepo;
import com.gwyne.StudentEval.models.Student;
import com.gwyne.StudentEval.repos.StudentRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AdminCourseService {

    private final CourseRepo courseRepo;
    private final StudentRepo studentRepo;
    private final ProfessorRepo profRepo;
    private final AdminCourseAssignmentService adminCourseAssignmentService;
    private final CourseAssignmentRepo courseAssignmentRepo;

    public AdminCourseService(
            CourseRepo courseRepo,
            StudentRepo studentRepo,
            ProfessorRepo profRepo,
            AdminCourseAssignmentService adminCourseAssignmentService,
            CourseAssignmentRepo courseAssignmentRepo
    ) {
        this.courseRepo = courseRepo;
        this.studentRepo = studentRepo;
        this.profRepo = profRepo;
        this.adminCourseAssignmentService = adminCourseAssignmentService;
        this.courseAssignmentRepo = courseAssignmentRepo;
    }

    // Get all courses
    public List<Course> getAllCourses() {
        return courseRepo.findAll();
    }

    // Add a new course
    public Course addCourse(Course course) {
        if (course.getId() != null && courseRepo.existsById(course.getId())) {
            throw new ResourceAlreadyExistException("Course with ID " + course.getId() + " already exists");
        }
        return courseRepo.save(course);
    }

    // Get course by ID
    public Optional<Course> getCourseById(String id) {
        return courseRepo.findById(id);
    }

    // Update course
    public Course updateCourse(Course course) {
        Course existingCourse = courseRepo.findById(course.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Course with ID " + course.getId() + " not found"));
        existingCourse.setName(course.getName());
        existingCourse.setCredits(course.getCredits());
        return courseRepo.save(existingCourse);
    }

    // Delete course
    public void deleteCourse(String courseId) {
        if (!courseRepo.existsById(courseId)) {
            throw new ResourceNotFoundException("Course with ID " + courseId + " not found");
        }
        List<CourseAssignment> assignments = courseAssignmentRepo.findByCourse_Id(courseId);
        adminCourseAssignmentService.deleteCourseAssignments(assignments);
        courseRepo.deleteById(courseId);
    }


    public Course addStudentToCourse(String courseId, String studentId) {
        Course course = courseRepo.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course with ID " + courseId + " not found"));
        Student student = studentRepo.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student with ID " + studentId + " not found"));


        return course;
    }


    public List<Course> findCoursesBySemester(String semesterId) {
        return courseRepo.findCoursesBySemester(semesterId);
    }
}
