package com.gwyne.StudentEval.models;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import org.hibernate.annotations.GenericGenerator;

@Entity
@Table(name = "EVALUATION_PERIOD")
public class EvaluationPeriod {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "uuid2")
    @Column(name = "PERIOD_ID", updatable = false, nullable = false, columnDefinition = "CHAR(36)")
    private String id;

    @ManyToOne
    @JoinColumn(name = "SEMESTER_ID", nullable = false)
    private Semester semester;

    @Column(name = "IS_OPEN", nullable = false)
    private boolean open = false;

    @Column(name = "OPEN_DATE")
    private LocalDateTime openDate;

    @Column(name = "CLOSE_DATE")
    private LocalDateTime closeDate;



    // Constructors
    public EvaluationPeriod() {}

    public EvaluationPeriod(Semester semester, boolean open, LocalDateTime openDate, LocalDateTime closeDate) {
        this.semester = semester;
        this.open = open;
        this.openDate = openDate;
        this.closeDate = closeDate;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Semester getSemester() {
        return semester;
    }

    public void setSemester(Semester semester) {
        this.semester = semester;
    }

    public boolean isOpen() {
        return open;
    }

    public void setOpen(boolean open) {
        this.open = open;
    }

    public LocalDateTime getOpenDate() {
        return openDate;
    }

    public void setOpenDate(LocalDateTime openDate) {
        this.openDate = openDate;
    }

    public LocalDateTime getCloseDate() {
        return closeDate;
    }

    public void setCloseDate(LocalDateTime closeDate) {
        this.closeDate = closeDate;
    }
}
