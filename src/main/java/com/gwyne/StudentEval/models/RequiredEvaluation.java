package com.gwyne.StudentEval.models;

import jakarta.persistence.*;
import org.hibernate.annotations.GenericGenerator;

import java.util.List;

@Entity
@Table(name = "REQUIRED_EVALUATION",
        uniqueConstraints = @UniqueConstraint(columnNames = {"STUDENT_ID", "PROFESSOR_ID", "COURSE_ID", "SEMESTER_ID"}))
public class RequiredEvaluation {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "uuid2")
    @Column(name = "REQUIRED_ID", updatable = false, nullable = false, columnDefinition = "CHAR(36)")
    private String id;

    @OneToOne
    @JoinColumn(name = "ASSIGNMENT_ID", nullable = false)
    private CourseAssignment assignment;

    @Column(name = "IS_COMPLETED", nullable = false)
    private boolean completed = false;

    @OneToOne(mappedBy = "requiredEvaluation")
    private Evaluation evaluation;

    // Constructors
    public RequiredEvaluation() {}

    public RequiredEvaluation(boolean completed, CourseAssignment assignment) {
        this.completed = completed;
        this.assignment = assignment;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public CourseAssignment getAssignment() {
        return assignment;
    }

    public void setAssignment(CourseAssignment assignment) {
        this.assignment = assignment;
    }

    public Evaluation getEvaluation() {
        return evaluation;
    }

    public void setEvaluation(Evaluation evaluation) {
        this.evaluation = evaluation;
    }
}
