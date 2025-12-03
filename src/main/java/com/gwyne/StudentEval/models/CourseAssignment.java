package com.gwyne.StudentEval.models;

import com.gwyne.StudentEval.security.Principal;
import jakarta.persistence.*;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.sql.ast.tree.update.Assignment;

import java.util.List;

@Entity
@Table(name = "COURSE_ASSIGNMENT",
        uniqueConstraints = @UniqueConstraint(columnNames = {"COURSE_ID","SEMESTER_ID","PROFESSOR_ID","STUDENT_ID"}))
public class CourseAssignment {

    @Id
    @Column(name = "ASSIGNMENT_ID", updatable = false, nullable = false, columnDefinition = "CHAR(36)")
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(
            name = "UUID",
            strategy = "uuid2"
    )
    private String id;

    @ManyToOne
    @JoinColumn(name = "COURSE_ID", nullable = false)
    private Course course;

    @ManyToOne
    @JoinColumn(name = "SEMESTER_ID", nullable = false)
    private Semester semester;

    @ManyToOne
    @JoinColumn(name = "PROFESSOR_ID", nullable = false)
    private Professor professor;

    @ManyToOne()
    @JoinColumn(name = "STUDENT_ID", nullable = false)
    private Student student;

    @OneToOne(mappedBy = "assignment")
    private RequiredEvaluation requiredEvaluation;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public Semester getSemester() {
        return semester;
    }

    public void setSemester(Semester semester) {
        this.semester = semester;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public RequiredEvaluation getRequiredEvaluation() {
        return requiredEvaluation;
    }

    public void setRequiredEvaluation(RequiredEvaluation requiredEvaluation) {
        this.requiredEvaluation = requiredEvaluation;
    }
}

