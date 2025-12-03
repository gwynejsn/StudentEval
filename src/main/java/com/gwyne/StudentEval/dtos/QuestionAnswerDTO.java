package com.gwyne.StudentEval.dtos;

public record QuestionAnswerDTO(
        String questionId,
        String questionText,
        int score,
        String comment,
        String studentId
) {}
