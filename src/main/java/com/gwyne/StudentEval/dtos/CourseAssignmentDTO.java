package com.gwyne.StudentEval.dtos;

public record CourseAssignmentDTO(
        String courseId,
        String semesterId,
        String professorId,
        String studentId
) {}
