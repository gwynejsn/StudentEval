package com.gwyne.StudentEval.dtos;

import java.time.LocalDate;

public record StudentDTO(
        String id,
        String firstName,
        String lastName,
        String email,
        LocalDate enrollmentDate
) {}