package com.gwyne.StudentEval.dtos;

public record EvaluationAnswerDTO(
        String questionId,
        int score,
        String comment
) {}