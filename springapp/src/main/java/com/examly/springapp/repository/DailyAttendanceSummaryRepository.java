package com.examly.springapp.repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.examly.springapp.model.DailyAttendanceSummary;

@Repository
public interface DailyAttendanceSummaryRepository extends JpaRepository<DailyAttendanceSummary,Integer> {
    
    @Query("SELECT d FROM DailyAttendanceSummary d WHERE d.empCode = :empCode")
    Page<DailyAttendanceSummary> findByEmpCode(@Param("empCode") String empCode, Pageable pageable);
}
