package com.gwyne.StudentEval.dtos;

public record ProfessorDTO(
        String id,
        String firstName,
        String lastName,
        String department,
        String email
) {
}
