package com.edupulse.result.repository;

import com.edupulse.result.model.AcademicRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AcademicRecordRepository extends JpaRepository<AcademicRecord, Long> {
    List<AcademicRecord> findByStudentIdOrderBySemesterAscSubjectCodeAsc(String studentId);
    List<AcademicRecord> findByStudentIdAndSemester(String studentId, Integer semester);
    List<AcademicRecord> findBySubjectCode(String subjectCode);

    @Query("SELECT r.grade, COUNT(r) FROM AcademicRecord r GROUP BY r.grade")
    List<Object[]> countByGradeGroup();

    @Query("SELECT AVG(r.gradePoint) FROM AcademicRecord r")
    Double calculateOverallAverageGradePoint();
}
