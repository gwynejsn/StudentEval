package com.gwyne.StudentEval.repos;

import com.gwyne.StudentEval.models.Semester;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SemesterRepo extends JpaRepository<Semester, String> {
    boolean existsBySchoolYearAndTerm(String schoolYear, String term);
}
