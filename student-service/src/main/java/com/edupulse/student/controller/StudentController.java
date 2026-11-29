package com.edupulse.student.controller;

import com.edupulse.student.model.Student;
import com.edupulse.student.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents(
            @RequestParam(name = "search", required = false) String search,
            @RequestParam(name = "department", required = false) String department,
            @RequestParam(name = "semester", required = false) Integer semester) {

        if (search != null && !search.trim().isEmpty()) {
            return ResponseEntity.ok(studentRepository.searchStudents(search.trim()));
        }
        if (department != null && !department.trim().isEmpty()) {
            return ResponseEntity.ok(studentRepository.findByDepartment(department.trim()));
        }
        if (semester != null) {
            return ResponseEntity.ok(studentRepository.findBySemester(semester));
        }

        return ResponseEntity.ok(studentRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable("id") Long id) {
        return studentRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/code/{studentId}")
    public ResponseEntity<?> getStudentByStudentId(@PathVariable("studentId") String studentId) {
        return studentRepository.findByStudentId(studentId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> createStudent(@RequestBody Student student) {
        if (student.getStudentId() == null || student.getStudentId().trim().isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("message", "Student ID is required"));
        }
        if (studentRepository.existsByStudentId(student.getStudentId())) {
            return ResponseEntity.badRequest().body(Map.of("message", "Student ID already exists"));
        }
        if (studentRepository.existsByEmail(student.getEmail())) {
            return ResponseEntity.badRequest().body(Map.of("message", "Email already exists"));
        }

        Student saved = studentRepository.save(student);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable("id") Long id, @RequestBody Student studentDetails) {
        return studentRepository.findById(id).map(student -> {
            student.setFirstName(studentDetails.getFirstName());
            student.setLastName(studentDetails.getLastName());
            student.setEmail(studentDetails.getEmail());
            student.setDepartment(studentDetails.getDepartment());
            student.setYear(studentDetails.getYear());
            student.setSemester(studentDetails.getSemester());
            student.setPhone(studentDetails.getPhone());
            student.setGender(studentDetails.getGender());
            student.setDob(studentDetails.getDob());
            student.setAddress(studentDetails.getAddress());
            student.setGuardianName(studentDetails.getGuardianName());
            student.setGuardianPhone(studentDetails.getGuardianPhone());
            student.setStatus(studentDetails.getStatus());

            Student updated = studentRepository.save(student);
            return ResponseEntity.ok(updated);
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable("id") Long id) {
        return studentRepository.findById(id).map(student -> {
            studentRepository.delete(student);
            return ResponseEntity.ok(Map.of("message", "Student deleted successfully"));
        }).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/stats/summary")
    public ResponseEntity<Map<String, Object>> getStudentStats() {
        long total = studentRepository.count();
        List<Object[]> deptCounts = studentRepository.countByDepartmentGroup();

        Map<String, Long> byDepartment = new HashMap<>();
        for (Object[] row : deptCounts) {
            byDepartment.put((String) row[0], (Long) row[1]);
        }

        Map<String, Object> stats = new HashMap<>();
        stats.put("totalStudents", total);
        stats.put("byDepartment", byDepartment);

        return ResponseEntity.ok(stats);
    }
}
