package com.example.internship_mgmt.repository;


import com.example.internship_mgmt.model.Internship;
import com.example.internship_mgmt.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.List;


@Repository
public interface InternshipRepository extends JpaRepository<Internship, Long> {


    // ✅ Find internships by status (e.g., "Ongoing", "Completed")
    List<Internship> findByStatus(String status);


    // ✅ Find internships by company name (exact match)
    List<Internship> findByCompanyName(String companyName);


    // ✅ Find internships by company name (partial match, case-insensitive)
    List<Internship> findByCompanyNameContainingIgnoreCase(String keyword);


    // ✅ Find internships by student
    List<Internship> findByStudent(Student student);


    // ✅ Find internships by student ID
    List<Internship> findByStudent_Id(Long studentId);


    // ✅ Example: Find internships by both status and company name
    List<Internship> findByStatusAndCompanyNameContainingIgnoreCase(String status, String companyName);
}

