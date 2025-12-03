package com.gwyne.StudentEval.models;

import java.time.LocalDate;
import java.util.List;

import com.gwyne.StudentEval.security.Principal;
import jakarta.persistence.*;

@Entity
@Table(name = "STUDENT")
public class Student {
  @Id
  @Column(name = "STUDENT_ID", columnDefinition="CHAR(10)")
  private String id;
  @Column(name = "STUDENT_FIRST_NAME", length = 10, nullable = false)
  private String firstName;
  @Column(name = "STUDENT_LAST_NAME", nullable = false)
  private String lastName;
  @Column(name = "STUDENT_EMAIL", nullable = false)
  private String email;
  @Column(name = "STUDENT_ENROLLMENT_DATE", nullable = false)
  private LocalDate enrollmentDate;
  @OneToOne(cascade = CascadeType.REMOVE)
  @JoinColumn(name = "PRINCIPAL_ID", referencedColumnName = "PRINCIPAL_ID", nullable = false)
  private Principal principal;
  @OneToMany(mappedBy = "student", cascade = CascadeType.REMOVE, orphanRemoval = true)
  private List<CourseAssignment> courseAssignments;

  public Student() {}

  public Student(String firstName, String lastName, String email) {
    this.firstName = firstName;
    this.lastName = lastName;
    this.email = email;
    this.enrollmentDate = LocalDate.now();
  }

  public String getId() {
    return id;
  }
  
  public void setId(String id) {
    this.id = id;
  }
  public String getFirstName() {
    return firstName;
  }
  public void setFirstName(String firstName) {
    this.firstName = firstName;
  }
  public String getLastName() {
    return lastName;
  }
  public void setLastName(String lastName) {
    this.lastName = lastName;
  }
  public String getEmail() {
    return email;
  }
  public void setEmail(String email) {
    this.email = email;
  }
  public LocalDate getEnrollmentDate() {
    return enrollmentDate;
  }
  public void setEnrollmentDate(LocalDate enrollmentDate) {
    this.enrollmentDate = enrollmentDate;
  }

  public Principal getPrincipal() {
    return principal;
  }

  public void setPrincipal(Principal principal) {
    this.principal = principal;
  }

  public List<CourseAssignment> getCourseAssignments() {
    return courseAssignments;
  }

  public void setCourseAssignments(List<CourseAssignment> courseAssignments) {
    this.courseAssignments = courseAssignments;
  }
}
