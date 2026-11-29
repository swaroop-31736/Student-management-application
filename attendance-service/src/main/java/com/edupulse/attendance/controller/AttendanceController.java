package com.edupulse.attendance.controller;

import com.edupulse.attendance.client.StudentClient;
import com.edupulse.attendance.dto.AttendanceSummaryDto;
import com.edupulse.attendance.dto.StudentDto;
import com.edupulse.attendance.model.AttendanceRecord;
import com.edupulse.attendance.model.AttendanceStatus;
import com.edupulse.attendance.repository.AttendanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired(required = false)
    private StudentClient studentClient;

    @PostMapping
    public ResponseEntity<?> recordAttendance(@RequestBody AttendanceRecord record) {
        if (record.getStudentId() == null || record.getSubjectCode() == null || record.getAttendanceDate() == null) {
            return ResponseEntity.badRequest().body(Map.of("message", "studentId, subjectCode, and attendanceDate are required"));
        }
        if (record.getStatus() == null) {
            record.setStatus(AttendanceStatus.PRESENT);
        }

        AttendanceRecord saved = attendanceRepository.save(record);
        return ResponseEntity.ok(saved);
    }

    @PostMapping("/batch")
    public ResponseEntity<?> recordBatchAttendance(@RequestBody List<AttendanceRecord> records) {
        if (records == null || records.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("message", "Attendance list cannot be empty"));
        }
        List<AttendanceRecord> savedRecords = attendanceRepository.saveAll(records);
        return ResponseEntity.ok(savedRecords);
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<AttendanceSummaryDto> getStudentAttendanceSummary(@PathVariable("studentId") String studentId) {
        List<AttendanceRecord> records = attendanceRepository.findByStudentIdOrderByAttendanceDateDesc(studentId);

        StudentDto student = null;
        if (studentClient != null) {
            try {
                student = studentClient.getStudentByStudentId(studentId);
            } catch (Exception e) {
                // Feign fallback if student-service is starting up
            }
        }

        long total = records.size();
        long attended = records.stream()
                .filter(r -> r.getStatus() == AttendanceStatus.PRESENT || r.getStatus() == AttendanceStatus.LATE)
                .count();

        double percentage = total > 0 ? Math.round(((double) attended / total) * 1000.0) / 10.0 : 0.0;
        boolean isEligible = percentage >= 75.0;

        // Subject breakdown
        Map<String, List<AttendanceRecord>> bySubject = records.stream()
                .collect(Collectors.groupingBy(AttendanceRecord::getSubjectCode));

        Map<String, AttendanceSummaryDto.SubjectAttendanceDto> breakdown = new HashMap<>();
        for (Map.Entry<String, List<AttendanceRecord>> entry : bySubject.entrySet()) {
            String subCode = entry.getKey();
            List<AttendanceRecord> subRecords = entry.getValue();
            String subName = subRecords.isEmpty() ? subCode : subRecords.get(0).getSubjectName();

            long subTotal = subRecords.size();
            long subAttended = subRecords.stream()
                    .filter(r -> r.getStatus() == AttendanceStatus.PRESENT || r.getStatus() == AttendanceStatus.LATE)
                    .count();
            double subPct = subTotal > 0 ? Math.round(((double) subAttended / subTotal) * 1000.0) / 10.0 : 0.0;

            breakdown.put(subCode, new AttendanceSummaryDto.SubjectAttendanceDto(subCode, subName, subTotal, subAttended, subPct));
        }

        AttendanceSummaryDto dto = new AttendanceSummaryDto();
        dto.setStudentId(studentId);
        dto.setStudent(student);
        dto.setTotalClasses(total);
        dto.setAttendedClasses(attended);
        dto.setAttendancePercentage(percentage);
        dto.setEligibleForExams(isEligible);
        dto.setSubjectBreakdown(breakdown);
        dto.setRecords(records);

        return ResponseEntity.ok(dto);
    }

    @GetMapping("/subject/{subjectCode}")
    public ResponseEntity<List<AttendanceRecord>> getSubjectAttendance(@PathVariable("subjectCode") String subjectCode) {
        return ResponseEntity.ok(attendanceRepository.findBySubjectCodeOrderByAttendanceDateDesc(subjectCode));
    }

    @GetMapping("/date/{date}")
    public ResponseEntity<List<AttendanceRecord>> getAttendanceByDate(
            @PathVariable("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(attendanceRepository.findByAttendanceDate(date));
    }

    @GetMapping("/all")
    public ResponseEntity<List<AttendanceRecord>> getAllRecords() {
        return ResponseEntity.ok(attendanceRepository.findAll());
    }

    @GetMapping("/stats/overview")
    public ResponseEntity<Map<String, Object>> getAttendanceStatsOverview() {
        long totalRecords = attendanceRepository.count();
        List<Object[]> statusCounts = attendanceRepository.countByStatusGroup();

        Map<String, Long> byStatus = new HashMap<>();
        for (Object[] row : statusCounts) {
            byStatus.put(row[0].toString(), (Long) row[1]);
        }

        long present = byStatus.getOrDefault("PRESENT", 0L) + byStatus.getOrDefault("LATE", 0L);
        double overallPercentage = totalRecords > 0 ? Math.round(((double) present / totalRecords) * 1000.0) / 10.0 : 0.0;

        Map<String, Object> stats = new HashMap<>();
        stats.put("totalRecords", totalRecords);
        stats.put("byStatus", byStatus);
        stats.put("overallAttendancePercentage", overallPercentage);

        return ResponseEntity.ok(stats);
    }
}
