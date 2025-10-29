package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.*;

import com.example.demo.Entity.Course;
import com.example.demo.Entity.LoginUser;
import com.example.demo.service.CourseService;

@RestController
@RequestMapping("/courses")
public class CourseController {

	    @Autowired
	    private CourseService courseService;

	    // Add new course (without syllabus)
	    @PostMapping("/course")
	    public String addCourse(@RequestBody Course course) {
	        courseService.addCourse(course);
	        return "Course Added";
	    }

	    // Upload syllabus for an existing course
	    @PostMapping("/{courseId}/upload")
	    public String uploadCourse(@PathVariable int courseId,@RequestParam("file") MultipartFile file) throws Exception {
	        courseService.uploadCourse(courseId, file);
	        return "Course with syllabus uploaded successfully";
	    }

	    // Download syllabus
	    @GetMapping("/download/{id}")
	    public ResponseEntity<byte[]> downloadSyllabus(@PathVariable int id) {
	        byte[] syllabus = courseService.dowloadSyllabus(id);

	        return ResponseEntity.ok()
	                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=syllabus_" + id + ".pdf")
	                .contentType(MediaType.APPLICATION_PDF)
	                .body(syllabus);
	    }
	        
		@GetMapping("/getCourse/{id}")
		public ResponseEntity getCourse(@PathVariable int id) {
			
		Course course =	courseService.getByCourseId(id);
			
			return new ResponseEntity<>(course,HttpStatus.OK);
		}
	    
		@DeleteMapping("deleteCourse/{id}")
		public ResponseEntity deleteUser(@PathVariable int id){
			
			courseService.deleteCourseId(id);
			
			return new ResponseEntity<>("Course Deleted Successfully",HttpStatus.OK);
		}
	    
	    
	    
	    @GetMapping("getAll")
	    public List<Course> getAllCourses(){
	    	
	    	return courseService.getAllCourses();
	    }
	    
}
