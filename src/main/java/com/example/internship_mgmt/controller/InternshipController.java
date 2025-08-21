package com.example.internship_mgmt.controller;


import com.example.internship_mgmt.model.Internship;
import com.example.internship_mgmt.service.InternshipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import java.util.List;


@RestController
@RequestMapping("/internships")
public class InternshipController {


    @Autowired
    private InternshipService internshipService;


    // Get all internships
    @GetMapping
    public List<Internship> getAllInternships() {
        return internshipService.getAllInternships();
    }


    // Get internship by ID
    @GetMapping("/{id}")
    public Internship getInternshipById(@PathVariable Long id) {
        return internshipService.getInternshipById(id);
    }


    // Create new internship
    @PostMapping
    public Internship createInternship(@RequestBody Internship internship) {
        return internshipService.saveInternship(internship);
    }


    // Update internship by ID
    @PutMapping("/{id}")
    public Internship updateInternship(@PathVariable Long id, @RequestBody Internship internship) {
        return internshipService.updateInternship(id, internship);
    }


    // Delete internship by ID
    @DeleteMapping("/{id}")
    public void deleteInternship(@PathVariable Long id) {
        internshipService.deleteInternship(id);
    }
}


