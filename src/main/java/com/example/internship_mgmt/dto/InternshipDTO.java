package com.example.internship_mgmt.dto;

public class InternshipDTO {
    
    private String companyName;
    private String status;
    private Long stud_id;

    // Constructors
    public InternshipDTO() {
    }

    public InternshipDTO(String companyName, String status, long stud_id) {
        this.companyName = companyName;
        this.status = status;
        this.stud_id = stud_id;
    }

    // Getters and Setters
    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getStudentId() {
        return stud_id;
    }

    public void setStudentId(Long stud_id) {
        this.stud_id = stud_id;
    }
}
