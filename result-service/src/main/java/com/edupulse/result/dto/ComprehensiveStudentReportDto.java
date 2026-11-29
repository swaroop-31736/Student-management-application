package com.edupulse.result.dto;

public class ComprehensiveStudentReportDto {
    private StudentDto studentProfile;
    private AttendanceSummaryDto attendanceReport;
    private TranscriptDto academicTranscript;
    private String academicStanding;
    private String examEligibilityStatus;
    private String generatedAt;

    public ComprehensiveStudentReportDto() {}

    public ComprehensiveStudentReportDto(StudentDto studentProfile, AttendanceSummaryDto attendanceReport, TranscriptDto academicTranscript, String academicStanding, String examEligibilityStatus, String generatedAt) {
        this.studentProfile = studentProfile;
        this.attendanceReport = attendanceReport;
        this.academicTranscript = academicTranscript;
        this.academicStanding = academicStanding;
        this.examEligibilityStatus = examEligibilityStatus;
        this.generatedAt = generatedAt;
    }

    public StudentDto getStudentProfile() { return studentProfile; }
    public void setStudentProfile(StudentDto studentProfile) { this.studentProfile = studentProfile; }
    public AttendanceSummaryDto getAttendanceReport() { return attendanceReport; }
    public void setAttendanceReport(AttendanceSummaryDto attendanceReport) { this.attendanceReport = attendanceReport; }
    public TranscriptDto getAcademicTranscript() { return academicTranscript; }
    public void setAcademicTranscript(TranscriptDto academicTranscript) { this.academicTranscript = academicTranscript; }
    public String getAcademicStanding() { return academicStanding; }
    public void setAcademicStanding(String academicStanding) { this.academicStanding = academicStanding; }
    public String getExamEligibilityStatus() { return examEligibilityStatus; }
    public void setExamEligibilityStatus(String examEligibilityStatus) { this.examEligibilityStatus = examEligibilityStatus; }
    public String getGeneratedAt() { return generatedAt; }
    public void setGeneratedAt(String generatedAt) { this.generatedAt = generatedAt; }
}
