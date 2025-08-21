package com.example.internship_mgmt.model;


import jakarta.persistence.*;


@Entity
public class Internship {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String companyName;
    private String status;


    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;


    // Constructors
    public Internship() {}


    public Internship(String companyName, String status, Student student) {
        this.companyName = companyName;
        this.status = status;
        this.student = student;
    }


    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }


    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }


    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }


    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
}

