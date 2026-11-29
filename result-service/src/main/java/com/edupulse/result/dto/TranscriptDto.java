package com.edupulse.result.dto;

import java.util.List;
import java.util.Map;

public class TranscriptDto {
    private String studentId;
    private StudentDto student;
    private int totalEarnedCredits;
    private double cgpa;
    private String overallDivision;
    private Map<Integer, SemesterTranscriptDto> semesterReports;
    private List<SemesterTranscriptDto> semesterList;

    public TranscriptDto() {}

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public StudentDto getStudent() { return student; }
    public void setStudent(StudentDto student) { this.student = student; }
    public int getTotalEarnedCredits() { return totalEarnedCredits; }
    public void setTotalEarnedCredits(int totalEarnedCredits) { this.totalEarnedCredits = totalEarnedCredits; }
    public double getCgpa() { return cgpa; }
    public void setCgpa(double cgpa) { this.cgpa = cgpa; }
    public String getOverallDivision() { return overallDivision; }
    public void setOverallDivision(String overallDivision) { this.overallDivision = overallDivision; }
    public Map<Integer, SemesterTranscriptDto> getSemesterReports() { return semesterReports; }
    public void setSemesterReports(Map<Integer, SemesterTranscriptDto> semesterReports) { this.semesterReports = semesterReports; }
    public List<SemesterTranscriptDto> getSemesterList() { return semesterList; }
    public void setSemesterList(List<SemesterTranscriptDto> semesterList) { this.semesterList = semesterList; }
}
