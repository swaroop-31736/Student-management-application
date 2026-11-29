package com.edupulse.result.dto;

import java.util.Map;

public class AttendanceSummaryDto {
    private String studentId;
    private long totalClasses;
    private long attendedClasses;
    private double attendancePercentage;
    private boolean isEligibleForExams;
    private Map<String, Object> subjectBreakdown;

    public AttendanceSummaryDto() {}

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public long getTotalClasses() { return totalClasses; }
    public void setTotalClasses(long totalClasses) { this.totalClasses = totalClasses; }
    public long getAttendedClasses() { return attendedClasses; }
    public void setAttendedClasses(long attendedClasses) { this.attendedClasses = attendedClasses; }
    public double getAttendancePercentage() { return attendancePercentage; }
    public void setAttendancePercentage(double attendancePercentage) { this.attendancePercentage = attendancePercentage; }
    public boolean isEligibleForExams() { return isEligibleForExams; }
    public void setEligibleForExams(boolean eligibleForExams) { isEligibleForExams = eligibleForExams; }
    public Map<String, Object> getSubjectBreakdown() { return subjectBreakdown; }
    public void setSubjectBreakdown(Map<String, Object> subjectBreakdown) { this.subjectBreakdown = subjectBreakdown; }
}
