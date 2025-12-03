package com.gwyne.StudentEval.models;

import com.gwyne.StudentEval.security.Principal;
import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table(name = "PROFESSOR")
public class Professor {
  @Id
  @Column(name = "PROFESSOR_ID", columnDefinition = "CHAR(10)")
  private String id;

  @Column(name = "PROFESSOR_FIRST_NAME", length = 30, nullable = false)
  private String firstName;

  @Column(name = "PROFESSOR_LAST_NAME", length = 20, nullable = false)
  private String lastName;

  @Column(name = "PROFESSOR_DEPARTMENT", length = 50, nullable = false)
  private String department;

  @Column(name = "PROFESSOR_EMAIL", length = 50, nullable = false)
  private String email;

  @OneToOne(cascade = CascadeType.REMOVE)
  @JoinColumn(name = "PRINCIPAL_ID", referencedColumnName = "PRINCIPAL_ID", nullable = false)
  private Principal principal;

  @OneToMany(mappedBy = "professor", cascade = CascadeType.ALL, orphanRemoval = true)
  private Set<CourseAssignment> assignments;

  public Professor() {}

  public Professor(String firstName, String lastName, String department, String email) {
    this.firstName = firstName;
    this.lastName = lastName;
    this.department = department;
    this.email = email;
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
  public String getDepartment() {
    return department;
  }
  public void setDepartment(String department) {
    this.department = department;
  }
  public String getEmail() {
    return email;
  }
  public void setEmail(String email) {
    this.email = email;
  }

  public Set<CourseAssignment> getAssignments() {
    return assignments;
  }

  public void setAssignments(Set<CourseAssignment> assignments) {
    this.assignments = assignments;
  }

  public Principal getPrincipal() {
    return principal;
  }

  public void setPrincipal(Principal principal) {
    this.principal = principal;
  }
}
