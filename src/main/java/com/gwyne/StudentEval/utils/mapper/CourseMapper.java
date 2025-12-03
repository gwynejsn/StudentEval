package com.gwyne.StudentEval.utils.mapper;

import com.gwyne.StudentEval.dtos.CourseDTO;
import com.gwyne.StudentEval.models.Course;

public class CourseMapper {
    public static Course toEntity(CourseDTO dto) {
        Course course = new Course();
        course.setId(dto.id());
        course.setCredits(dto.credits());
        course.setName(dto.name());
        return course;
    }

    public static CourseDTO toDto(Course course) {
        return  new CourseDTO(
                course.getId(),
                course.getName(), course.getCredits()
        );
    }
}
