package com.gwyne.StudentEval.dtos;

import java.util.List;

public record QuestionView(
        String questionText,
        double averageScore,
        double barWidthPercent,
        List<QuestionAnswerDTO> answers
) {}
