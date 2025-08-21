package com.example.internship_mgmt.repository;

import com.example.internship_mgmt.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // ✅ Custom query methods (Spring Data JPA auto-implements these)

    // Find students by department
    List<Student> findByDepartment(String department);

    // Find students by name (exact match)
    List<Student> findByName(String name);

    // Find students whose name contains a given string (case-insensitive)
    List<Student> findByNameContainingIgnoreCase(String name);

    // Find students by email
    Student findByEmail(String email);

    // Example: Find all students in a department whose name contains a keyword
    List<Student> findByDepartmentAndNameContainingIgnoreCase(String department, String name);
}
