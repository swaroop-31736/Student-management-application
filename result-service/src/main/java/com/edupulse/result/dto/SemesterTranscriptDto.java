package com.edupulse.result.dto;

import com.edupulse.result.model.AcademicRecord;
import java.util.List;

public class SemesterTranscriptDto {
    private Integer semester;
    private List<AcademicRecord> subjects;
    private int totalCredits;
    private double totalCreditPoints;
    private double sgpa;
    private boolean passedAll;

    public SemesterTranscriptDto() {}

    public SemesterTranscriptDto(Integer semester, List<AcademicRecord> subjects, int totalCredits, double totalCreditPoints, double sgpa, boolean passedAll) {
        this.semester = semester;
        this.subjects = subjects;
        this.totalCredits = totalCredits;
        this.totalCreditPoints = totalCreditPoints;
        this.sgpa = sgpa;
        this.passedAll = passedAll;
    }

    public Integer getSemester() { return semester; }
    public void setSemester(Integer semester) { this.semester = semester; }
    public List<AcademicRecord> getSubjects() { return subjects; }
    public void setSubjects(List<AcademicRecord> subjects) { this.subjects = subjects; }
    public int getTotalCredits() { return totalCredits; }
    public void setTotalCredits(int totalCredits) { this.totalCredits = totalCredits; }
    public double getTotalCreditPoints() { return totalCreditPoints; }
    public void setTotalCreditPoints(double totalCreditPoints) { this.totalCreditPoints = totalCreditPoints; }
    public double getSgpa() { return sgpa; }
    public void setSgpa(double sgpa) { this.sgpa = sgpa; }
    public boolean isPassedAll() { return passedAll; }
    public void setPassedAll(boolean passedAll) { this.passedAll = passedAll; }
}
