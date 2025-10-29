package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.EnrollmentDTO;
import com.example.demo.Entity.Enrollment;
import com.example.demo.service.EnrollmentService;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {

	   
	   private final EnrollmentService enrollmentService;
	

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @PostMapping("/add/{batchId}/{userId}")
    public Enrollment addEnrollment(@PathVariable int batchId, @PathVariable int userId) {
        return enrollmentService.enrollUser(batchId, userId);
    }

    // GET API → fetch all enrollments
    @GetMapping
    public List<EnrollmentDTO> getAll() {
        return enrollmentService.getAllEnrollments().stream().map(EnrollmentDTO::new).toList();
        		
    }
    }
