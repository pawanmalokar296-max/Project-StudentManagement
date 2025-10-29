package com.example.demo.service;

import java.util.List;

import com.example.demo.Entity.Enrollment;

public interface EnrollmentService {
	public Enrollment enrollUser(int batchId, int userId);
	  public List<Enrollment> getAllEnrollments();
}
