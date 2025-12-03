package com.gwyne.StudentEval.dtos;

public record CompletedEvaluationDTO(
        String id,
        String courseName,
        String professorName,
        String schoolYear,
        String term
) {}

