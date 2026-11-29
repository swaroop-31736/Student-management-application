package com.edupulse.auth.config;

import com.edupulse.auth.model.Role;
import com.edupulse.auth.model.User;
import com.edupulse.auth.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.count() == 0) {
            // Seed Admin
            User admin = new User(
                    "admin",
                    "admin@edupulse.edu",
                    passwordEncoder.encode("admin123"),
                    "System Administrator",
                    Role.ROLE_ADMIN,
                    "ADMINISTRATION",
                    null
            );
            userRepository.save(admin);

            // Seed Faculty
            User faculty1 = new User(
                    "faculty",
                    "faculty@edupulse.edu",
                    passwordEncoder.encode("faculty123"),
                    "Dr. Alan Turing",
                    Role.ROLE_FACULTY,
                    "Computer Science",
                    null
            );
            userRepository.save(faculty1);

            User faculty2 = new User(
                    "prof_shannon",
                    "shannon@edupulse.edu",
                    passwordEncoder.encode("faculty123"),
                    "Prof. Claude Shannon",
                    Role.ROLE_FACULTY,
                    "Information Technology",
                    null
            );
            userRepository.save(faculty2);

            // Seed Students
            User student1 = new User(
                    "student",
                    "swaroop@edupulse.edu",
                    passwordEncoder.encode("student123"),
                    "Swaroop Varma",
                    Role.ROLE_STUDENT,
                    "Computer Science",
                    "STU202401"
            );
            userRepository.save(student1);

            User student2 = new User(
                    "ananya_rao",
                    "ananya@edupulse.edu",
                    passwordEncoder.encode("student123"),
                    "Ananya Rao",
                    Role.ROLE_STUDENT,
                    "Computer Science",
                    "STU202402"
            );
            userRepository.save(student2);
        }
    }
}
