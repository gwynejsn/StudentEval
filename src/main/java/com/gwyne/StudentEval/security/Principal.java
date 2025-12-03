package com.gwyne.StudentEval.security;

import com.gwyne.StudentEval.models.Professor;
import com.gwyne.StudentEval.models.Student;
import jakarta.persistence.*;
import org.hibernate.annotations.GenericGenerator;

@Entity
@Table(name = "PRINCIPAL")
public class Principal {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(
            name = "UUID",
            strategy = "uuid2"
    )
    @Column(name = "PRINCIPAL_ID", updatable = false, nullable = false, columnDefinition = "CHAR(36)")
    private String principalId;

    @Column(name = "PRINCIPAL_USER_NAME", nullable = false, unique = true)
    private String principalUserName;

    @Column(name = "PRINCIPAL_PASSWORD", nullable = false)
    private String principalPassword;

    @Enumerated(EnumType.STRING)
    @Column(name = "PRINCIPAL_ROLE", nullable = false)
    private Role principalRole;

    @OneToOne(mappedBy = "principal")
    private Student student;

    @OneToOne(mappedBy = "principal")
    private Professor professor;


    public String getPrincipalId() {
        return principalId;
    }

    public void setPrincipalId(String principalId) {
        this.principalId = principalId;
    }

    public String getPrincipalUserName() {
        return principalUserName;
    }

    public void setPrincipalUserName(String principalUserName) {
        this.principalUserName = principalUserName;
    }

    public String getPrincipalPassword() {
        return principalPassword;
    }

    public void setPrincipalPassword(String principalPassword) {
        this.principalPassword = principalPassword;
    }

    public Role getPrincipalRole() {
        return principalRole;
    }

    public void setPrincipalRole(Role principalRole) {
        this.principalRole = principalRole;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }
}