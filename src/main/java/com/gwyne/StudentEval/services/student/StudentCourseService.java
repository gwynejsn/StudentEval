package com.gwyne.StudentEval.services.student;

import com.gwyne.StudentEval.models.Course;
import com.gwyne.StudentEval.repos.CourseRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentCourseService {

    private final CourseRepo courseRepo;

    public StudentCourseService(CourseRepo courseRepo) {
        this.courseRepo = courseRepo;
    }

    public List<Course> getAllCourses(String studentId) {
        return  courseRepo.findCoursesByStudentId(studentId);
    }
}
