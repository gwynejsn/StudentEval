package com.gwyne.StudentEval.dtos;

public record CourseAssignmentSummary (
        String courseId,
        String courseName,
        Integer courseCredits,
        Long studentCount,
        Long professorCount
) {}
