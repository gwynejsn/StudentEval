package com.gwyne.StudentEval.models;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.*;
import org.hibernate.annotations.GenericGenerator;

@Entity
@Table(name = "SEMESTER")
public class Semester {

    @Id
    @GeneratedValue(generator = "semesterUUID")
    @GenericGenerator(name = "semesterUUID", strategy = "uuid2")
    @Column(name = "SEMESTER_ID", columnDefinition = "CHAR(36)", nullable = false)
    private String id;


    @Column(name = "SCHOOL_YEAR", nullable = false, length = 15)
    private String schoolYear;

    @Column(name = "TERM", nullable = false, length = 10)
    private String term;

    @Column(name = "START_DATE", nullable = false)
    private LocalDate startDate;

    @Column(name = "END_DATE", nullable = false)
    private LocalDate endDate;

    @OneToMany(mappedBy = "semester", cascade = CascadeType.REMOVE, orphanRemoval = true)
    private List<CourseAssignment> courseAssignments;

    // Constructors
    public Semester() {}

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSchoolYear() {
        return schoolYear;
    }

    public void setSchoolYear(String schoolYear) {
        this.schoolYear = schoolYear;
    }

    public String getTerm() {
        return term;
    }

    public void setTerm(String term) {
        this.term = term;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public List<CourseAssignment> getCourseAssignments() {
        return courseAssignments;
    }

    public void setCourseAssignments(List<CourseAssignment> courseAssignments) {
        this.courseAssignments = courseAssignments;
    }
}
