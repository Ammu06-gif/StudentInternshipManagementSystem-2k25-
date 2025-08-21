package com.example.internship_mgmt.service;


import com.example.internship_mgmt.model.Internship;
import com.example.internship_mgmt.repository.InternshipRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;


@Service
public class InternshipService {


    @Autowired
    private InternshipRepository internshipRepository;


    public List<Internship> getAllInternships() {
        return internshipRepository.findAll();
    }


    public Internship getInternshipById(Long id) {
        return internshipRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Internship not found with ID: " + id));
    }


    public Internship saveInternship(Internship internship) {
        return internshipRepository.save(internship);
    }


    public Internship updateInternship(Long id, Internship updatedInternship) {
        Internship internship = getInternshipById(id);
        internship.setCompanyName(updatedInternship.getCompanyName());
        internship.setStatus(updatedInternship.getStatus());
        internship.setStudent(updatedInternship.getStudent());
        return internshipRepository.save(internship);
    }


    public void deleteInternship(Long id) {
        internshipRepository.deleteById(id);
    }
}

