package com.gwyne.StudentEval.services.professor;

import com.gwyne.StudentEval.repos.StudentRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProfessorStudentService {
    private final StudentRepo studentRepo;

    public ProfessorStudentService(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }


    public int getCountOfStudentsTaughtByProfessor(String professorId) {
        return studentRepo.countStudentsTaughtByProfessor(professorId);
    }
}
