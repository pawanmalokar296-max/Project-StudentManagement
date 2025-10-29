package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.Entity.Course;
import com.example.demo.Repository.CourseRepository;

@Service
public class CourseServiceImpl implements CourseService {
    
       @Autowired
       private CourseRepository courseRepository;

       @Override
       public void addCourse(Course course) {
           courseRepository.save(course);
       }

       @Override
       public Course uploadCourse(int courseId, MultipartFile syllabusFile) throws Exception {
           Course course = courseRepository.findById(courseId)
                   .orElseThrow(() -> new RuntimeException("Course not found with ID: " + courseId));

           course.setSyllabus(syllabusFile.getBytes());
           course.setSyllbusFileType(syllabusFile.getContentType());
           course.setSyllbusFileName(syllabusFile.getOriginalFilename());

           return courseRepository.save(course);
       }

       @Override
       public byte[] dowloadSyllabus(Integer courseId) {
           Course course = courseRepository.findById(courseId)
                   .orElseThrow(() -> new RuntimeException("Course not found with ID: " + courseId));
           return course.getSyllabus();
       }

	@Override
	public List<Course> getAllCourses() {
		// TODO Auto-generated method stub
		return courseRepository.findAll();
	}

	@Override
	public Course getByCourseId(int id) {
		// TODO Auto-generated method stub
		
		return courseRepository.findById(id).orElseThrow();
	}

	@Override
	public void deleteCourseId(int id) {
		// TODO Auto-generated method stub
		Course course=  courseRepository.findById(id).orElseThrow();
		
		courseRepository.delete(course);
	}

	
   }



