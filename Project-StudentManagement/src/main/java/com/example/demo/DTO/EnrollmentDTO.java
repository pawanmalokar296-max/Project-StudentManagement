package com.example.demo.DTO;

import com.example.demo.Entity.Enrollment;

public class EnrollmentDTO {

	private int enrollmentId;
	private String userName;
	private String batchName;
	
	public EnrollmentDTO(Enrollment e) {
		
		this.enrollmentId=e.getId();
		this.batchName=e.getBatch().getName();
		this.userName=e.getLoginUser().getFirstName();
	
	}

	public int getEnrollmentId() {
		return enrollmentId;
	}

	public void setEnrollmentId(int enrollmentId) {
		this.enrollmentId = enrollmentId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getBatchName() {
		return batchName;
	}

	public void setBatchName(String batchName) {
		this.batchName = batchName;
	}
	
	
	
}
