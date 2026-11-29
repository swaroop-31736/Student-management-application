package com.edupulse.attendance.config;

import com.edupulse.attendance.model.AttendanceRecord;
import com.edupulse.attendance.model.AttendanceStatus;
import com.edupulse.attendance.repository.AttendanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Override
    public void run(String... args) {
        if (attendanceRepository.count() == 0) {
            List<AttendanceRecord> records = new ArrayList<>();
            LocalDate baseDate = LocalDate.now().minusDays(10);

            String[] students = {"STU202401", "STU202402", "STU202403", "STU202404", "STU202405", "STU202406"};
            String[][] courses = {
                    {"CS301", "Distributed Systems & SOA", "5"},
                    {"CS302", "Cloud Computing & DevOps", "5"},
                    {"CS303", "Database Architecture & SQL", "5"},
                    {"CS304", "Design Patterns & Microservices", "5"}
            };

            for (int day = 0; day < 10; day++) {
                LocalDate date = baseDate.plusDays(day);
                // Skip weekends
                if (date.getDayOfWeek().getValue() >= 6) continue;

                for (String[] course : courses) {
                    for (int sIdx = 0; sIdx < students.length; sIdx++) {
                        String stuId = students[sIdx];
                        // Give Swaroop (STU202401) high attendance ~90%, STU202403 ~80%, etc.
                        AttendanceStatus status = AttendanceStatus.PRESENT;
                        if ((day + sIdx) % 7 == 0) {
                            status = AttendanceStatus.ABSENT;
                        } else if ((day + sIdx) % 9 == 0) {
                            status = AttendanceStatus.LATE;
                        }

                        records.add(new AttendanceRecord(
                                stuId,
                                course[0],
                                course[1],
                                Integer.parseInt(course[2]),
                                date,
                                status,
                                status == AttendanceStatus.ABSENT ? "Uninformed Leave" : "Regular Session",
                                "Prof. Claude Shannon"
                        ));
                    }
                }
            }

            attendanceRepository.saveAll(records);
        }
    }
}
