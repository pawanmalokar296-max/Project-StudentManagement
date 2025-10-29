package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Enrollment;

@Service
public interface EnrollmentRepository extends JpaRepository<Enrollment, Integer> {

}
