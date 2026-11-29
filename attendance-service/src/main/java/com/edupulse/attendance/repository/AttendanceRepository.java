package com.edupulse.attendance.repository;

import com.edupulse.attendance.model.AttendanceRecord;
import com.edupulse.attendance.model.AttendanceStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AttendanceRepository extends JpaRepository<AttendanceRecord, Long> {
    List<AttendanceRecord> findByStudentIdOrderByAttendanceDateDesc(String studentId);
    List<AttendanceRecord> findBySubjectCodeOrderByAttendanceDateDesc(String subjectCode);
    List<AttendanceRecord> findByAttendanceDate(LocalDate attendanceDate);

    long countByStudentId(String studentId);
    long countByStudentIdAndStatus(String studentId, AttendanceStatus status);

    @Query("SELECT r FROM AttendanceRecord r WHERE r.studentId = :studentId AND r.subjectCode = :subjectCode")
    List<AttendanceRecord> findByStudentIdAndSubjectCode(@Param("studentId") String studentId, @Param("subjectCode") String subjectCode);

    @Query("SELECT r.status, COUNT(r) FROM AttendanceRecord r GROUP BY r.status")
    List<Object[]> countByStatusGroup();
}
