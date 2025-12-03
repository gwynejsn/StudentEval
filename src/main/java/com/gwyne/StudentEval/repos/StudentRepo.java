package com.gwyne.StudentEval.repos;

import com.gwyne.StudentEval.models.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface StudentRepo extends JpaRepository<Student, String>{

    Optional<Student> findByEmail(String email);

    @Query("""
        SELECT COUNT(s) FROM Student s
        JOIN CourseAssignment ca ON s.id = ca.student.id
        WHERE ca.professor.id = :professorId
    """)
    int countStudentsTaughtByProfessor(String professorId);

    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(@Param("email") String email,
                                         @Param("studentId") String studentId);
}
