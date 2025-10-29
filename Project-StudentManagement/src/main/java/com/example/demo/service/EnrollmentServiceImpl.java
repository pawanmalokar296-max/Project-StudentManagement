package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Entity.Batch;
import com.example.demo.Entity.Enrollment;
import com.example.demo.Entity.LoginUser;
import com.example.demo.Repository.BatchRepository;
import com.example.demo.Repository.EnrollmentRepository;
import com.example.demo.Repository.UserRepository;

@Service
public class EnrollmentServiceImpl implements EnrollmentService {

	
    private final EnrollmentRepository enrollmentRepository;
    private final BatchRepository batchRepository;
    private final UserRepository userRepository;

	public  EnrollmentServiceImpl(EnrollmentRepository enrollmentRepository,BatchRepository batchRepository,UserRepository userRepository) 
	{
        this.enrollmentRepository = enrollmentRepository;
        this.batchRepository = batchRepository;
        this.userRepository = userRepository;
    }

    public Enrollment enrollUser(int batchId, int userId) {
        Batch batch = batchRepository.findById(batchId).orElseThrow();
        LoginUser user = userRepository.findById(userId).orElseThrow();

        Enrollment enrollment = new Enrollment();
        enrollment.setBatch(batch);
        enrollment.setLoginUser(user);
        enrollment.setStatus("loding");
        enrollment.setLocalDateTime(LocalDateTime.now());

        return enrollmentRepository.save(enrollment);
    }

    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }
}
