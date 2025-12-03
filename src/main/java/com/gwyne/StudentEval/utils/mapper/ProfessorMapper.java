package com.gwyne.StudentEval.utils.mapper;

import com.gwyne.StudentEval.models.Professor;
import com.gwyne.StudentEval.dtos.ProfessorDTO;

public class ProfessorMapper {
    public static Professor toEntity(ProfessorDTO dto) {
        Professor prof = new Professor();
        prof.setId(dto.id());
        prof.setFirstName(dto.firstName());
        prof.setLastName(dto.lastName());
        prof.setEmail(dto.email());
        prof.setDepartment(dto.department());
        prof.setEmail(dto.email());
        return prof;
    }

    public static ProfessorDTO toDTO(Professor prof) {
        return new ProfessorDTO(
                prof.getId(),
                prof.getFirstName(),
                prof.getLastName(),
                prof.getDepartment(),
                prof.getEmail()
        );
    }
}
