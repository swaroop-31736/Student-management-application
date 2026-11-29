package com.edupulse.attendance.dto;

import com.edupulse.attendance.model.AttendanceRecord;
import java.util.List;
import java.util.Map;

public class AttendanceSummaryDto {
    private String studentId;
    private StudentDto student;
    private long totalClasses;
    private long attendedClasses;
    private double attendancePercentage;
    private boolean isEligibleForExams; // > 75%
    private Map<String, SubjectAttendanceDto> subjectBreakdown;
    private List<AttendanceRecord> records;

    public static class SubjectAttendanceDto {
        private String subjectCode;
        private String subjectName;
        private long total;
        private long attended;
        private double percentage;

        public SubjectAttendanceDto() {}

        public SubjectAttendanceDto(String subjectCode, String subjectName, long total, long attended, double percentage) {
            this.subjectCode = subjectCode;
            this.subjectName = subjectName;
            this.total = total;
            this.attended = attended;
            this.percentage = percentage;
        }

        public String getSubjectCode() { return subjectCode; }
        public void setSubjectCode(String subjectCode) { this.subjectCode = subjectCode; }
        public String getSubjectName() { return subjectName; }
        public void setSubjectName(String subjectName) { this.subjectName = subjectName; }
        public long getTotal() { return total; }
        public void setTotal(long total) { this.total = total; }
        public long getAttended() { return attended; }
        public void setAttended(long attended) { this.attended = attended; }
        public double getPercentage() { return percentage; }
        public void setPercentage(double percentage) { this.percentage = percentage; }
    }

    public AttendanceSummaryDto() {}

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public StudentDto getStudent() { return student; }
    public void setStudent(StudentDto student) { this.student = student; }
    public long getTotalClasses() { return totalClasses; }
    public void setTotalClasses(long totalClasses) { this.totalClasses = totalClasses; }
    public long getAttendedClasses() { return attendedClasses; }
    public void setAttendedClasses(long attendedClasses) { this.attendedClasses = attendedClasses; }
    public double getAttendancePercentage() { return attendancePercentage; }
    public void setAttendancePercentage(double attendancePercentage) { this.attendancePercentage = attendancePercentage; }
    public boolean isEligibleForExams() { return isEligibleForExams; }
    public void setEligibleForExams(boolean eligibleForExams) { isEligibleForExams = eligibleForExams; }
    public Map<String, SubjectAttendanceDto> getSubjectBreakdown() { return subjectBreakdown; }
    public void setSubjectBreakdown(Map<String, SubjectAttendanceDto> subjectBreakdown) { this.subjectBreakdown = subjectBreakdown; }
    public List<AttendanceRecord> getRecords() { return records; }
    public void setRecords(List<AttendanceRecord> records) { this.records = records; }
}
