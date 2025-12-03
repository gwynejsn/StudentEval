package com.gwyne.StudentEval.utils.mapper;

import com.gwyne.StudentEval.models.Student;
import com.gwyne.StudentEval.dtos.StudentDTO;

public class StudentMapper {

    public static StudentDTO toDTO(Student student) {
        return new StudentDTO(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getEnrollmentDate()
        );
    }

    public static  Student toEntity(StudentDTO dto) {
        Student student = new Student();
        student.setId(dto.id());
        student.setFirstName(dto.firstName());
        student.setLastName(dto.lastName());
        student.setEmail(dto.email());
        student.setEnrollmentDate(dto.enrollmentDate());
        return student;
    }
}
