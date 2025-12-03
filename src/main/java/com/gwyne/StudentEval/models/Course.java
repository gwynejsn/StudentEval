package com.gwyne.StudentEval.models;


import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "COURSE")
public class Course {
  @Id
  @Column(name = "COURSE_ID", length = 12)
  private String id;

  @Column(name = "COURSE_NAME", length = 50, nullable = false)
  private String name;

  @Column(name = "COURSE_CREDITS", nullable = false)
  private int credits;

  @OneToMany(mappedBy = "course", cascade = CascadeType.REMOVE, orphanRemoval = true)
  private List<CourseAssignment> courseAssignments;


  public Course() {}

  public Course(String name, int credits) {
    this.name = name;
    this.credits = credits;
  }

  public String getId() {
    return id;
  }
  public void setId(String id) {
    this.id = id;
  }
  public String getName() {
    return name;
  }
  public void setName(String name) {
    this.name = name;
  }
  public int getCredits() {
    return credits;
  }
  public void setCredits(int credits) {
    this.credits = credits;
  }

  public List<CourseAssignment> getCourseAssignments() {
    return courseAssignments;
  }

  public void setCourseAssignments(List<CourseAssignment> courseAssignments) {
    this.courseAssignments = courseAssignments;
  }

  @Override
  public String toString() {
    return "Course{" +
            "id='" + id + '\'' +
            ", name='" + name + '\'' +
            ", credits=" + credits +
            '}';
  }
}