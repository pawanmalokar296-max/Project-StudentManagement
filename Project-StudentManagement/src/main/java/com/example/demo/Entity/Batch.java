package com.example.demo.Entity;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Batch {
    
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String name;
	private LocalDate startDate;
	private LocalDate endDate;
	private LocalTime time;
	private String capacity;
	private String offline_loction;
	private String online_loction;
	
	  @ManyToOne
	  @JoinColumn(name = "course_id")
	  private Course course;
	    
	 @ManyToOne
	 @JoinColumn(name = "trainer_id")
	 private Trainer trainer;
	  
	 @OneToMany(mappedBy = "batch",cascade = CascadeType.ALL)
	 @JsonIgnoreProperties("batch")
	 private List<Enrollment> enrollments = new ArrayList<>();	 
	 

	public List<Enrollment> getEnrollments() {
		return enrollments;
	}
	public void setEnrollments(List<Enrollment> enrollments) {
		this.enrollments = enrollments;
	}
	
	public Trainer getTrainer() {
		return trainer;
	}
	public void setTrainer(Trainer trainer) {
		this.trainer = trainer;
	}
	public Course getCourse() {
			return course;
		}
		public void setCourse(Course course) {
			this.course = course;
		}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public LocalDate getStartDate() {
		return startDate;
	}
	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}
	public LocalDate getEndDate() {
		return endDate;
	}
	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}
	public LocalTime getTime() {
		return time;
	}
	public void setTime(LocalTime time) {
		this.time = time;
	}
	public String getCapacity() {
		return capacity;
	}
	public void setCapacity(String capacity) {
		this.capacity = capacity;
	}
	public String getOffline_loction() {
		return offline_loction;
	}
	public void setOffline_loction(String offline_loction) {
		this.offline_loction = offline_loction;
	}
	public String getOnline_loction() {
		return online_loction;
	}
	public void setOnline_loction(String online_loction) {
		this.online_loction = online_loction;
	}
	
	
}
