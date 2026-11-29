package com.edupulse.result.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "academic_records")
public class AcademicRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String studentId; // e.g. STU202401

    @Column(nullable = false)
    private Integer semester; // 1 to 8

    private String academicYear; // e.g. "2024-2025"

    @Column(nullable = false)
    private String subjectCode; // e.g. CS301

    @Column(nullable = false)
    private String subjectName; // e.g. Distributed Systems & SOA

    private Integer credits = 3;

    private Double internalMarks = 0.0; // out of 40

    private Double externalMarks = 0.0; // out of 60

    private Double totalMarks = 0.0; // out of 100

    private String grade = "F"; // O, A+, A, B+, B, C, F

    private Double gradePoint = 0.0; // 10, 9, 8, 7, 6, 5, 0

    private String status = "PASS"; // PASS, FAIL

    private LocalDateTime createdAt;

    @PrePersist
    @PreUpdate
    public void calculateGrade() {
        if (this.internalMarks == null) this.internalMarks = 0.0;
        if (this.externalMarks == null) this.externalMarks = 0.0;
        this.totalMarks = this.internalMarks + this.externalMarks;

        if (this.totalMarks >= 90) {
            this.grade = "O";
            this.gradePoint = 10.0;
            this.status = "PASS";
        } else if (this.totalMarks >= 80) {
            this.grade = "A+";
            this.gradePoint = 9.0;
            this.status = "PASS";
        } else if (this.totalMarks >= 70) {
            this.grade = "A";
            this.gradePoint = 8.0;
            this.status = "PASS";
        } else if (this.totalMarks >= 60) {
            this.grade = "B+";
            this.gradePoint = 7.0;
            this.status = "PASS";
        } else if (this.totalMarks >= 50) {
            this.grade = "B";
            this.gradePoint = 6.0;
            this.status = "PASS";
        } else if (this.totalMarks >= 40) {
            this.grade = "C";
            this.gradePoint = 5.0;
            this.status = "PASS";
        } else {
            this.grade = "F";
            this.gradePoint = 0.0;
            this.status = "FAIL";
        }

        if (this.createdAt == null) {
            this.createdAt = LocalDateTime.now();
        }
    }

    public AcademicRecord() {}

    public AcademicRecord(String studentId, Integer semester, String academicYear, String subjectCode,
                          String subjectName, Integer credits, Double internalMarks, Double externalMarks) {
        this.studentId = studentId;
        this.semester = semester;
        this.academicYear = academicYear;
        this.subjectCode = subjectCode;
        this.subjectName = subjectName;
        this.credits = credits != null ? credits : 3;
        this.internalMarks = internalMarks;
        this.externalMarks = externalMarks;
        calculateGrade();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public Integer getSemester() {
        return semester;
    }

    public void setSemester(Integer semester) {
        this.semester = semester;
    }

    public String getAcademicYear() {
        return academicYear;
    }

    public void setAcademicYear(String academicYear) {
        this.academicYear = academicYear;
    }

    public String getSubjectCode() {
        return subjectCode;
    }

    public void setSubjectCode(String subjectCode) {
        this.subjectCode = subjectCode;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public Integer getCredits() {
        return credits;
    }

    public void setCredits(Integer credits) {
        this.credits = credits;
    }

    public Double getInternalMarks() {
        return internalMarks;
    }

    public void setInternalMarks(Double internalMarks) {
        this.internalMarks = internalMarks;
    }

    public Double getExternalMarks() {
        return externalMarks;
    }

    public void setExternalMarks(Double externalMarks) {
        this.externalMarks = externalMarks;
    }

    public Double getTotalMarks() {
        return totalMarks;
    }

    public void setTotalMarks(Double totalMarks) {
        this.totalMarks = totalMarks;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public Double getGradePoint() {
        return gradePoint;
    }

    public void setGradePoint(Double gradePoint) {
        this.gradePoint = gradePoint;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
