package com.gwyne.StudentEval.dtos;

import java.time.LocalDate;

public record SemesterDTO(
        String id,
        String schoolYear,
        String term,
        LocalDate startDate,
        LocalDate endDate
) {
}
