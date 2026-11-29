package com.edupulse.result.config;

import com.edupulse.result.model.AcademicRecord;
import com.edupulse.result.repository.AcademicRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private AcademicRecordRepository academicRecordRepository;

    @Override
    public void run(String... args) {
        if (academicRecordRepository.count() == 0) {
            List<AcademicRecord> records = new ArrayList<>();

            // Swaroop Varma (STU202401) - Sem 1 to Sem 5
            records.add(new AcademicRecord("STU202401", 1, "2022-2023", "CS101", "Introduction to Programming & C", 4, 38.0, 56.0));
            records.add(new AcademicRecord("STU202401", 1, "2022-2023", "MA101", "Linear Algebra & Calculus", 4, 35.0, 52.0));
            records.add(new AcademicRecord("STU202401", 1, "2022-2023", "PH101", "Engineering Physics", 3, 36.0, 54.0));

            records.add(new AcademicRecord("STU202401", 2, "2022-2023", "CS102", "Object Oriented Programming Java", 4, 39.0, 58.0));
            records.add(new AcademicRecord("STU202401", 2, "2022-2023", "CS103", "Digital Logic Design", 3, 37.0, 51.0));
            records.add(new AcademicRecord("STU202401", 2, "2022-2023", "MA102", "Discrete Mathematics", 4, 34.0, 50.0));

            records.add(new AcademicRecord("STU202401", 3, "2023-2024", "CS201", "Data Structures", 4, 38.0, 55.0));
            records.add(new AcademicRecord("STU202401", 3, "2023-2024", "CS202", "Computer Organization & Architecture", 3, 36.0, 53.0));
            records.add(new AcademicRecord("STU202401", 3, "2023-2024", "CS203", "Design and Analysis of Algorithms", 4, 39.0, 57.0));

            records.add(new AcademicRecord("STU202401", 4, "2023-2024", "CS204", "Database Management Systems", 4, 37.0, 56.0));
            records.add(new AcademicRecord("STU202401", 4, "2023-2024", "CS205", "Operating Systems", 4, 36.0, 52.0));
            records.add(new AcademicRecord("STU202401", 4, "2023-2024", "CS206", "Computer Networks", 3, 38.0, 54.0));

            records.add(new AcademicRecord("STU202401", 5, "2024-2025", "CS301", "Distributed Systems & SOA", 4, 39.0, 58.0));
            records.add(new AcademicRecord("STU202401", 5, "2024-2025", "CS302", "Cloud Computing & DevOps", 4, 37.0, 55.0));
            records.add(new AcademicRecord("STU202401", 5, "2024-2025", "CS303", "Database Architecture & SQL", 3, 38.0, 57.0));
            records.add(new AcademicRecord("STU202401", 5, "2024-2025", "CS304", "Design Patterns & Microservices", 4, 40.0, 59.0));

            // Ananya Rao (STU202402) - Sem 5
            records.add(new AcademicRecord("STU202402", 5, "2024-2025", "CS301", "Distributed Systems & SOA", 4, 37.0, 54.0));
            records.add(new AcademicRecord("STU202402", 5, "2024-2025", "CS302", "Cloud Computing & DevOps", 4, 38.0, 56.0));
            records.add(new AcademicRecord("STU202402", 5, "2024-2025", "CS303", "Database Architecture & SQL", 3, 36.0, 53.0));
            records.add(new AcademicRecord("STU202402", 5, "2024-2025", "CS304", "Design Patterns & Microservices", 4, 39.0, 58.0));

            // Rahul Sharma (STU202403) - Sem 3
            records.add(new AcademicRecord("STU202403", 3, "2024-2025", "AI201", "Foundations of Artificial Intelligence", 4, 35.0, 48.0));
            records.add(new AcademicRecord("STU202403", 3, "2024-2025", "AI202", "Probability & Statistics for Data Science", 4, 34.0, 47.0));
            records.add(new AcademicRecord("STU202403", 3, "2024-2025", "AI203", "Python for Machine Learning", 3, 38.0, 55.0));

            // Karthik Menon (STU202405) - Sem 7
            records.add(new AcademicRecord("STU202405", 7, "2024-2025", "EC401", "VLSI System Design", 4, 36.0, 50.0));
            records.add(new AcademicRecord("STU202405", 7, "2024-2025", "EC402", "Wireless Communications & 5G", 4, 34.0, 49.0));
            records.add(new AcademicRecord("STU202405", 7, "2024-2025", "EC403", "Embedded IoT Systems", 3, 38.0, 56.0));

            academicRecordRepository.saveAll(records);
        }
    }
}
