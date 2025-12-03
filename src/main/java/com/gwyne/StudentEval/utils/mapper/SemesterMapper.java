package com.gwyne.StudentEval.utils.mapper;

import com.gwyne.StudentEval.models.Semester;
import com.gwyne.StudentEval.dtos.SemesterDTO;

public class SemesterMapper {

    public static Semester toEntity(SemesterDTO dto) {
        Semester semester = new Semester();
        if (dto.id() != null) {
            semester.setId(dto.id());
        }
        semester.setSchoolYear(dto.schoolYear());
        semester.setTerm(dto.term());
        semester.setStartDate(dto.startDate());
        semester.setEndDate(dto.endDate());
        return semester;
    }

    public static SemesterDTO toDTO(Semester semester) {
        return new SemesterDTO(
                semester.getId(),
                semester.getSchoolYear(),
                semester.getTerm(),
                semester.getStartDate(),
                semester.getEndDate()
        );
    }
}
