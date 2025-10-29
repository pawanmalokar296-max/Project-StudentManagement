package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.ProfileDTO;
import com.example.demo.DTO.SignUp;
import com.example.demo.Entity.LoginUser;
import com.example.demo.service.UserService;

import jakarta.validation.Valid;

@RestController
public class UserController {

	@Autowired
	UserService userService;

	@PostMapping("SignUp")
	public ResponseEntity saveStudent(@Valid @RequestBody SignUp signUp) {

		userService.saveUser(signUp);

		return new ResponseEntity("SignUp Successful", HttpStatus.CREATED);
	}

	@PutMapping("/updateProfile/{userName}")
	public ResponseEntity updateProfile(@PathVariable String userName, @RequestBody ProfileDTO profileDTO) {
		
	    LoginUser updatedUser = (LoginUser) userService.saveUpdateProfile(userName, profileDTO);
	    return new ResponseEntity<>(updatedUser, HttpStatus.OK);
	}
	
	@DeleteMapping("deleteUser/{userName}")
	public ResponseEntity deleteUser(@PathVariable String userName){
		
		userService.deleteUser(userName);
		
		return new ResponseEntity<>("User Deleted Successfully",HttpStatus.OK);
	}
	
	@GetMapping("/getUser/{userName}")
	public ResponseEntity getUser(@PathVariable String userName) {
		
	LoginUser user=	userService.getUserByuserName(userName);
		
		return new ResponseEntity<>(user,HttpStatus.OK);
	}

}
	

