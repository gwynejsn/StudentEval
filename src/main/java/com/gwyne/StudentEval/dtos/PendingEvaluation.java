package com.gwyne.StudentEval.dtos;

import com.gwyne.StudentEval.models.RequiredEvaluation;

public record PendingEvaluation(
        String professorName,
        String professorEmail,
        String professorId,
        String courseId,
        String courseName,
        String schoolYear,
        String term,
        RequiredEvaluation requiredEvaluation
) {
}
