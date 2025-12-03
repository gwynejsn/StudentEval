package com.gwyne.StudentEval.repos;

import com.gwyne.StudentEval.models.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CourseRepo extends JpaRepository<Course, String> {

    @Query("""
           SELECT DISTINCT c
           FROM Course c
           JOIN CourseAssignment ca ON ca.course = c
           WHERE ca.semester.id = :semesterId
           """)
    List<Course> findCoursesBySemester(@Param("semesterId") String semesterId);

    @Query("""
    SELECT DISTINCT c
    FROM Course c
    JOIN CourseAssignment ca ON ca.course = c
    WHERE ca.student.id = :studentId
    """)
    List<Course> findCoursesByStudentId(String studentId);

    @Query("""
    SELECT DISTINCT c
    FROM Course c
    JOIN CourseAssignment ca ON ca.course = c
    WHERE ca.professor.id = :professorId
    """)
    List<Course> findCoursesByProfessorId(String professorId);


}
