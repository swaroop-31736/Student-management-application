package com.edupulse.result.controller;

import com.edupulse.result.client.AttendanceClient;
import com.edupulse.result.client.StudentClient;
import com.edupulse.result.dto.*;
import com.edupulse.result.model.AcademicRecord;
import com.edupulse.result.repository.AcademicRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/results")
public class ResultController {

    @Autowired
    private AcademicRecordRepository academicRecordRepository;

    @Autowired(required = false)
    private StudentClient studentClient;

    @Autowired(required = false)
    private AttendanceClient attendanceClient;

    @PostMapping
    public ResponseEntity<?> addOrUpdateRecord(@RequestBody AcademicRecord record) {
        if (record.getStudentId() == null || record.getSubjectCode() == null || record.getSemester() == null) {
            return ResponseEntity.badRequest().body(Map.of("message", "studentId, subjectCode, and semester are required"));
        }
        record.calculateGrade();
        AcademicRecord saved = academicRecordRepository.save(record);
        return ResponseEntity.ok(saved);
    }

    @PostMapping("/batch")
    public ResponseEntity<?> addBatchRecords(@RequestBody List<AcademicRecord> records) {
        if (records == null || records.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("message", "Record list cannot be empty"));
        }
        records.forEach(AcademicRecord::calculateGrade);
        List<AcademicRecord> saved = academicRecordRepository.saveAll(records);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<TranscriptDto> getStudentTranscript(@PathVariable("studentId") String studentId) {
        List<AcademicRecord> records = academicRecordRepository.findByStudentIdOrderBySemesterAscSubjectCodeAsc(studentId);

        StudentDto student = null;
        if (studentClient != null) {
            try {
                student = studentClient.getStudentByStudentId(studentId);
            } catch (Exception e) {
                // Fallback during init
            }
        }

        Map<Integer, List<AcademicRecord>> bySemester = records.stream()
                .collect(Collectors.groupingBy(AcademicRecord::getSemester, TreeMap::new, Collectors.toList()));

        Map<Integer, SemesterTranscriptDto> semesterReports = new HashMap<>();
        List<SemesterTranscriptDto> semesterList = new ArrayList<>();

        int totalCredits = 0;
        double totalWeightedPoints = 0.0;

        for (Map.Entry<Integer, List<AcademicRecord>> entry : bySemester.entrySet()) {
            int sem = entry.getKey();
            List<AcademicRecord> semRecords = entry.getValue();

            int semCredits = semRecords.stream().mapToInt(AcademicRecord::getCredits).sum();
            double semPoints = semRecords.stream().mapToDouble(r -> r.getCredits() * r.getGradePoint()).sum();
            double sgpa = semCredits > 0 ? Math.round((semPoints / semCredits) * 100.0) / 100.0 : 0.0;
            boolean passedAll = semRecords.stream().allMatch(r -> "PASS".equalsIgnoreCase(r.getStatus()));

            SemesterTranscriptDto semDto = new SemesterTranscriptDto(sem, semRecords, semCredits, semPoints, sgpa, passedAll);
            semesterReports.put(sem, semDto);
            semesterList.add(semDto);

            totalCredits += semCredits;
            totalWeightedPoints += semPoints;
        }

        double cgpa = totalCredits > 0 ? Math.round((totalWeightedPoints / totalCredits) * 100.0) / 100.0 : 0.0;

        String division = "First Class with Distinction";
        if (cgpa < 6.0) division = "Second Class";
        else if (cgpa < 7.5) division = "First Class";

        TranscriptDto transcript = new TranscriptDto();
        transcript.setStudentId(studentId);
        transcript.setStudent(student);
        transcript.setTotalEarnedCredits(totalCredits);
        transcript.setCgpa(cgpa);
        transcript.setOverallDivision(division);
        transcript.setSemesterReports(semesterReports);
        transcript.setSemesterList(semesterList);

        return ResponseEntity.ok(transcript);
    }

    @GetMapping("/student/{studentId}/semester/{semester}")
    public ResponseEntity<List<AcademicRecord>> getStudentSemesterRecords(
            @PathVariable("studentId") String studentId, @PathVariable("semester") Integer semester) {
        return ResponseEntity.ok(academicRecordRepository.findByStudentIdAndSemester(studentId, semester));
    }

    /**
     * Inter-Service Aggregator Endpoint (Attendance -> Student -> Result)
     */
    @GetMapping("/student/{studentId}/comprehensive-report")
    public ResponseEntity<ComprehensiveStudentReportDto> getComprehensiveReport(@PathVariable("studentId") String studentId) {
        StudentDto student = null;
        if (studentClient != null) {
            try {
                student = studentClient.getStudentByStudentId(studentId);
            } catch (Exception e) {
                // Fallback
            }
        }

        AttendanceSummaryDto attendance = null;
        if (attendanceClient != null) {
            try {
                attendance = attendanceClient.getStudentAttendanceSummary(studentId);
            } catch (Exception e) {
                // Fallback
            }
        }

        // Generate transcript
        TranscriptDto transcript = getStudentTranscript(studentId).getBody();

        String standing = "Good Standing";
        if (transcript != null && transcript.getCgpa() < 5.0) {
            standing = "Academic Probation";
        } else if (transcript != null && transcript.getCgpa() >= 9.0) {
            standing = "Dean's Honour List";
        }

        String eligibility = "ELIGIBLE FOR SEMESTER EXAMINATIONS";
        if (attendance != null && !attendance.isEligibleForExams()) {
            eligibility = "INELIGIBLE - SHORTAGE OF ATTENDANCE (< 75%)";
        }

        ComprehensiveStudentReportDto report = new ComprehensiveStudentReportDto(
                student,
                attendance,
                transcript,
                standing,
                eligibility,
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
        );

        return ResponseEntity.ok(report);
    }

    @GetMapping("/all")
    public ResponseEntity<List<AcademicRecord>> getAllRecords() {
        return ResponseEntity.ok(academicRecordRepository.findAll());
    }

    @GetMapping("/stats/overview")
    public ResponseEntity<Map<String, Object>> getResultStatsOverview() {
        long totalRecords = academicRecordRepository.count();
        List<Object[]> gradeCounts = academicRecordRepository.countByGradeGroup();
        Double avgGpa = academicRecordRepository.calculateOverallAverageGradePoint();

        Map<String, Long> byGrade = new HashMap<>();
        for (Object[] row : gradeCounts) {
            byGrade.put((String) row[0], (Long) row[1]);
        }

        Map<String, Object> stats = new HashMap<>();
        stats.put("totalRecords", totalRecords);
        stats.put("byGrade", byGrade);
        stats.put("averageGradePoint", avgGpa != null ? Math.round(avgGpa * 100.0) / 100.0 : 0.0);

        return ResponseEntity.ok(stats);
    }
}
