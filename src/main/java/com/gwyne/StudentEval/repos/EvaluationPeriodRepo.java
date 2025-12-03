package com.gwyne.StudentEval.repos;

import com.gwyne.StudentEval.models.EvaluationPeriod;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface EvaluationPeriodRepo extends JpaRepository<EvaluationPeriod, String> {
    void deleteBySemesterId(String id);
    Optional<EvaluationPeriod> findBySemester_Id(String id);

    List<EvaluationPeriod> findAllBySemester_Id(String id);


    @Modifying
    @Transactional
    @Query("UPDATE EvaluationPeriod e " +
            "SET e.open = false, e.closeDate = :closeTime, e.openDate = null " +
            "WHERE e.semester.id = :semesterId")
    void closeAllBySemester_Id(@Param("semesterId") String semesterId,
                               @Param("closeTime") LocalDateTime closeTime);

    @Modifying
    @Transactional
    @Query("UPDATE EvaluationPeriod e " +
            "SET e.open = true, e.openDate = :openTime, e.closeDate = null " +
            "WHERE e.semester.id = :semesterId")
    void openAllBySemester_Id(@Param("semesterId") String semesterId,
                              @Param("openTime") LocalDateTime openTime);
}
