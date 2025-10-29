package com.example.demo.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.example.demo.Entity.Course;

public interface CourseService {

	    void addCourse(Course course);
	    public Course getByCourseId(int id);
	    public void deleteCourseId(int id);
	    Course uploadCourse(int courseId, MultipartFile syllabusFile) throws Exception;
	    byte[] dowloadSyllabus(Integer courseId);
	    public List<Course> getAllCourses();
	    
	}
	
