package com.edupulse.student.config;

import com.edupulse.student.model.Student;
import com.edupulse.student.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public void run(String... args) {
        if (studentRepository.count() == 0) {
            List<Student> initialStudents = Arrays.asList(
                    new Student("STU202401", "Swaroop", "Varma", "swaroop@edupulse.edu", "Computer Science",
                            3, 5, "+91 9876543210", "Male", LocalDate.of(2003, 5, 14),
                            "Plot 42, Jubilee Hills, Hyderabad", "Ramesh Varma", "+91 9876543211", "ACTIVE", LocalDate.of(2022, 8, 1)),

                    new Student("STU202402", "Ananya", "Rao", "ananya@edupulse.edu", "Computer Science",
                            3, 5, "+91 9876543220", "Female", LocalDate.of(2003, 8, 22),
                            "Flat 102, Green Meadows, Bengaluru", "Srinivas Rao", "+91 9876543221", "ACTIVE", LocalDate.of(2022, 8, 1)),

                    new Student("STU202403", "Rahul", "Sharma", "rahul.s@edupulse.edu", "AI & Data Science",
                            2, 3, "+91 9876543230", "Male", LocalDate.of(2004, 2, 10),
                            "12th Cross, Indiranagar, Bengaluru", "Prakash Sharma", "+91 9876543231", "ACTIVE", LocalDate.of(2023, 8, 1)),

                    new Student("STU202404", "Pooja", "Patel", "pooja.p@edupulse.edu", "AI & Data Science",
                            2, 3, "+91 9876543240", "Female", LocalDate.of(2004, 11, 5),
                            "Sector 14, Gandhinagar, Gujarat", "Mukesh Patel", "+91 9876543241", "ACTIVE", LocalDate.of(2023, 8, 1)),

                    new Student("STU202405", "Karthik", "Menon", "karthik.m@edupulse.edu", "Electronics & Comm",
                            4, 7, "+91 9876543250", "Male", LocalDate.of(2002, 7, 19),
                            "Marine Drive, Kochi, Kerala", "Venugopal Menon", "+91 9876543251", "ACTIVE", LocalDate.of(2021, 8, 1)),

                    new Student("STU202406", "Sneha", "Reddy", "sneha.r@edupulse.edu", "Electronics & Comm",
                            4, 7, "+91 9876543260", "Female", LocalDate.of(2002, 9, 30),
                            "Banjara Hills Rd No 3, Hyderabad", "Mohan Reddy", "+91 9876543261", "ACTIVE", LocalDate.of(2021, 8, 1)),

                    new Student("STU202407", "Vikram", "Aditya", "vikram.a@edupulse.edu", "Mechanical Eng",
                            1, 1, "+91 9876543270", "Male", LocalDate.of(2005, 4, 12),
                            "Anna Nagar 4th Avenue, Chennai", "K. Aditya", "+91 9876543271", "ACTIVE", LocalDate.of(2024, 8, 1)),

                    new Student("STU202408", "Divya", "Nair", "divya.n@edupulse.edu", "Computer Science",
                            1, 1, "+91 9876543280", "Female", LocalDate.of(2005, 6, 25),
                            "MG Road, Trivandrum, Kerala", "Suresh Nair", "+91 9876543281", "ACTIVE", LocalDate.of(2024, 8, 1))
            );

            studentRepository.saveAll(initialStudents);
        }
    }
}
