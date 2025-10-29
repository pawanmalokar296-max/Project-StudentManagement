package com.example.demo.Entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Course {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String courseName;
    private String description;
    private int duration;

    @Lob
    private byte[] syllabus;

    private String syllbusFileType;
    private String syllbusFileName;
    
     @OneToMany(mappedBy = "course",cascade = CascadeType.ALL)
     private List<Batch> batch = new ArrayList<>();
     
     @ManyToOne
     @JoinColumn(name = "trainer_id")
     private Trainer trainer;
    
	public List<Batch> getBatch() {
		return batch;
	}
	public void setBatches(List<Batch> batch) {
		this.batch = batch;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getCourseName() {
		return courseName;
	}
	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public int getDuration() {
		return duration;
	}
	public void setDuration(int duration) {
		this.duration = duration;
	}
	public byte[] getSyllabus() {
		return syllabus;
	}
	public void setSyllabus(byte[] syllabus) {
		this.syllabus = syllabus;
	}
	public String getSyllbusFileType() {
		return syllbusFileType;
	}
	public void setSyllbusFileType(String syllbusFileType) {
		this.syllbusFileType = syllbusFileType;
	}
	public String getSyllbusFileName() {
		return syllbusFileName;
	}
	public void setSyllbusFileName(String syllbusFileName) {
		this.syllbusFileName = syllbusFileName;
	}
	
}
